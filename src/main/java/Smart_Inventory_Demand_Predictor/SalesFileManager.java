package Smart_Inventory_Demand_Predictor;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SalesFileManager {
    public void exportSalesReport() {
        String query = "SELECT product_id, product_name, SUM(quantity) AS totalQuantity, SUM(total_amount) AS totalRevenue FROM sales GROUP BY product_id, product_name";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
             FileWriter writer = new FileWriter("SalesReport.txt")) {
            writer.write("===== SALES REPORT =====\n\n");
            while (rs.next()) {
                writer.write("Product ID: " + rs.getInt("product_id") + "\n");
                writer.write("Product Name: " + rs.getString("product_name") + "\n");
                writer.write("Total Quantity Sold: " + rs.getInt("totalQuantity") + "\n");
                writer.write("Total Revenue: Rs. " + rs.getDouble("totalRevenue") + "\n");
                writer.write("-----------------------------\n");
            }
            System.out.println("Sales Report Exported Successfully!");
        } catch (SQLException | IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
