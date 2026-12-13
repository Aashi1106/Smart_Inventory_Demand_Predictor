
package Smart_Inventory_Demand_Predictor;

import java.sql.*;
import java.util.ArrayList;

public class JDBCManager {

    // CREATE TABLE
    public void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS products (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "price DOUBLE, " +
                "stock INT)";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("Table created successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // CREATE / INSERT
    public void insertProduct(Product p) {

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());

            ps.executeUpdate();

            System.out.println("Product inserted!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // READ
    public ArrayList<Product> getProducts() {

        ArrayList<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Product p = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                );

                products.add(p);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return products;
    }

    // UPDATE
    public void updateStock(int id, int stock) {

        String sql = "UPDATE products SET stock = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, stock);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Stock updated!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DELETE
    public void deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Product deleted!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
