package Smart_Inventory_Demand_Predictor;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class FileManager {
    public void saveReport() {
        String query = "SELECT COUNT(*) AS totalProducts, COALESCE(SUM(stock),0) AS totalStock, COALESCE(SUM(price * stock),0) AS totalValue FROM product";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query);
             FileWriter writer = new FileWriter("InventoryReport.txt")) {
            if (rs.next()) {
                writer.write("===== INVENTORY REPORT =====\n");
                writer.write("Total Products: " + rs.getInt("totalProducts") + "\n");
                writer.write("Total Stock: " + rs.getInt("totalStock") + "\n");
                writer.write("Total Inventory Value: Rs. " + rs.getDouble("totalValue") + "\n");
            }
            System.out.println("Report saved successfully!");
            System.out.println("File Name: InventoryReport.txt");
        } catch (SQLException | IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
