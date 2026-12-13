
package Smart_Inventory_Demand_Predictor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InventoryManager {

    ProductDAO dao = new ProductDAO();

    // Add Product
    public void addProduct(Product p)
            throws DuplicateProductException, SQLException {

        if (p.getId() <= 0) {
            System.out.println("Invalid Product ID!");
            return;
        }

        if (p.getName() == null || p.getName().trim().isEmpty()) {
            System.out.println("Product Name cannot be empty!");
            return;
        }

        if (p.getPrice() <= 0) {
            System.out.println("Price must be greater than zero!");
            return;
        }

        if (p.getStock() < 0) {
            System.out.println("Stock cannot be negative!");
            return;
        }

        Product existing = dao.searchProduct(p.getId());

        if (existing != null)
            throw new DuplicateProductException("Product already exists!");

        dao.insertProduct(p);
        System.out.println("Product added successfully!");
    }

    // Search Product
    public Product searchProduct(int id)
            throws ProductNotFoundException, SQLException {

        Product p = dao.searchProduct(id);

        if (p == null)
            throw new ProductNotFoundException("Product not found!");

        return p;
    }

    // View Products
    public void viewProducts() throws SQLException {
        dao.viewProducts();
    }

    // Update Stock
    public void updateStock(int id, int stock)
            throws ProductNotFoundException, SQLException {

        Product p = searchProduct(id);

        if (stock < 0) {
            System.out.println("Invalid Stock!");
            return;
        }

        Product updated = new Product(
                p.getId(), p.getName(), p.getPrice(), stock
        );

        dao.updateProduct(updated);
        System.out.println("Stock updated!");
    }

    // Delete Product
    public void deleteProduct(int id)
            throws ProductNotFoundException, SQLException {

        searchProduct(id);
        dao.deleteProduct(id);

        System.out.println("Product deleted!");
    }

    // Sell Product using JDBC Transaction
    public void sellProduct(int id, int quantity)
            throws ProductNotFoundException,
            InsufficientStockException, SQLException {

        if (quantity <= 0) {
            System.out.println("Invalid Quantity!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                String query =
                        "SELECT * FROM product WHERE id = ? FOR UPDATE";

                Product p;

                try (PreparedStatement ps = con.prepareStatement(query)) {

                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next())
                            throw new ProductNotFoundException(
                                    "Product Not Found!"
                            );

                        p = new Product(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getDouble("price"),
                                rs.getInt("stock")
                        );
                    }
                }

                if (quantity > p.getStock())
                    throw new InsufficientStockException(
                            "Not Enough Stock!"
                    );

                int remainingStock = p.getStock() - quantity;
                double totalAmount = p.getPrice() * quantity;

                // Update Product Stock
                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE product SET stock = ? WHERE id = ?")) {

                    ps.setInt(1, remainingStock);
                    ps.setInt(2, id);
                    ps.executeUpdate();
                }

                // Insert Sales Record
                String insertQuery =
                        "INSERT INTO sales (product_id, product_name, quantity, total_amount, sale_date) VALUES (?, ?, ?, ?, ?)";

                try (PreparedStatement ps =
                             con.prepareStatement(insertQuery)) {

                    ps.setInt(1, p.getId());
                    ps.setString(2, p.getName());
                    ps.setInt(3, quantity);
                    ps.setDouble(4, totalAmount);
                    ps.setDate(5, java.sql.Date.valueOf(
                            java.time.LocalDate.now()
                    ));

                    ps.executeUpdate();
                }

                // Commit Transaction
                con.commit();

                System.out.println("\nSale Successful!");
                System.out.println("Product: " + p.getName());
                System.out.println("Quantity Sold: " + quantity);
                System.out.println("Total Amount: Rs. " + totalAmount);
                System.out.println("Remaining Stock: " + remainingStock);

                // Automatic Low Stock Alert
                Product updatedProduct = new Product(
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        remainingStock
                );

                new StockMonitor().checkStock(updatedProduct);

            } catch (ProductNotFoundException |
                     InsufficientStockException |
                     SQLException e) {

                con.rollback();
                throw e;

            } catch (RuntimeException e) {

                con.rollback();
                throw e;
            }
        }
    }
}
