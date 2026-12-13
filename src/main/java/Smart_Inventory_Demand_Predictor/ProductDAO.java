
package Smart_Inventory_Demand_Predictor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {

    // CREATE: Insert Product
    public void insertProduct(Product p) throws SQLException {

        String query = "INSERT INTO product (id, name, price, stock) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());

            ps.executeUpdate();

            System.out.println("Product inserted successfully!");
        }
    }

    // READ: View All Products
    public void viewProducts() throws SQLException {

        String query = "SELECT * FROM product ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                Product p = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                );

                p.display();
                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No Products Found!");
            }
        }
    }

    // SEARCH: Find Product by ID
    public Product searchProduct(int id) throws SQLException {

        String query = "SELECT * FROM product WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getInt("stock")
                    );
                }

                return null;
            }
        }
    }

    // UPDATE: Update Product
    public void updateProduct(Product p) throws SQLException {

        String query = "UPDATE product SET name=?, price=?, stock=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }
        }
    }

    // DELETE: Delete Product
    public void deleteProduct(int id) throws SQLException {

        String query = "DELETE FROM product WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }
        }
    }

    // Display Low Stock Products
    public void viewLowStockProducts() throws SQLException {

        String query = "SELECT * FROM product WHERE stock <= 10 ORDER BY stock";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== LOW STOCK PRODUCTS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                Product p = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                );

                p.display();
                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No Low Stock Products Found!");
            }
        }
    }
}
