package Smart_Inventory_Demand_Predictor;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class ReportGenerator {
    public void generateReport() {
        String query = "SELECT COUNT(*) AS totalProducts, COALESCE(SUM(stock),0) AS totalStock, COALESCE(SUM(price * stock),0) AS totalValue FROM product";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                System.out.println("\n===== INVENTORY REPORT =====");
                System.out.println("Total Products: " + rs.getInt("totalProducts"));
                System.out.println("Total Stock: " + rs.getInt("totalStock"));
                System.out.println("Total Inventory Value: Rs. " + rs.getDouble("totalValue"));
                System.out.println("============================");
            }
        } catch (SQLException e) {
            System.out.println("Report Error: " + e.getMessage());
        }
    }
}
