
package Smart_Inventory_Demand_Predictor;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class SalesDAO {

    // Insert Sales Record
    public void insertSale(SalesRecord sale) throws SQLException {

        String query = "INSERT INTO sales (product_id, product_name, quantity, total_amount, sale_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, sale.getProductId());
            ps.setString(2, sale.getProductName());
            ps.setInt(3, sale.getQuantity());
            ps.setDouble(4, sale.getTotalAmount());
            ps.setDate(5, Date.valueOf(sale.getSaleDate()));

            ps.executeUpdate();

            System.out.println("Sales Record Saved Successfully!");
        }
    }

    // Get Sales History using ArrayList
    public int[] getSalesHistory(int productId) throws SQLException {

        String query = "SELECT quantity FROM sales WHERE product_id = ? ORDER BY sale_id";

        ArrayList<Integer> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(rs.getInt("quantity"));
                }
            }
        }

        int[] sales = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            sales[i] = list.get(i);
        }

        return sales;
    }

    // Demonstrate Iterator
    public void displaySalesHistory(int productId) throws SQLException {

        int[] history = getSalesHistory(productId);

        ArrayList<Integer> sales = new ArrayList<>();

        for (int quantity : history) {
            sales.add(quantity);
        }

        Iterator<Integer> iterator = sales.iterator();

        System.out.println("Sales History:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // Sort Sales History using Collections and Comparator
    public void sortSalesHistory(int productId) throws SQLException {

        int[] history = getSalesHistory(productId);

        ArrayList<Integer> sales = new ArrayList<>();

        for (int quantity : history) {
            sales.add(quantity);
        }

        Collections.sort(sales, Comparator.reverseOrder());

        System.out.println("Sales Sorted in Descending Order:");

        for (int quantity : sales) {
            System.out.println(quantity);
        }
    }

    // Generate Sales Report
    public void generateSalesReport() throws SQLException {

        String query = "SELECT COUNT(*) AS totalSales, COALESCE(SUM(quantity),0) AS totalQuantity, COALESCE(SUM(total_amount),0) AS totalRevenue FROM sales";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\n===== SALES REPORT =====");
                System.out.println("Total Sales: " + rs.getInt("totalSales"));
                System.out.println("Total Quantity Sold: " + rs.getInt("totalQuantity"));
                System.out.println("Total Revenue: Rs. " + rs.getDouble("totalRevenue"));
            }
        }
    }

    // Product Wise Sales Analysis
    public void productWiseSalesAnalysis() throws SQLException {

        String query = "SELECT product_id, product_name, SUM(quantity) AS totalQuantity, SUM(total_amount) AS totalRevenue FROM sales GROUP BY product_id, product_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== PRODUCT WISE SALES ANALYSIS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Total Quantity Sold: " + rs.getInt("totalQuantity"));
                System.out.println("Total Revenue: Rs. " + rs.getDouble("totalRevenue"));
                System.out.println("--------------------------------");
            }

            if (!found) {
                System.out.println("No Sales Records Found!");
            }
        }
    }

    // Search Sales by Date
    public void searchSalesByDate(String date) throws SQLException {

        String query = "SELECT * FROM sales WHERE sale_date = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDate(1, Date.valueOf(date));

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== SALES BY DATE =====");

                while (rs.next()) {

                    found = true;

                    System.out.println("Sale ID: " + rs.getInt("sale_id"));
                    System.out.println("Product Name: " + rs.getString("product_name"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));
                    System.out.println("Total Amount: Rs. " + rs.getDouble("total_amount"));
                    System.out.println("Sale Date: " + rs.getDate("sale_date"));
                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("No Sales Found for this Date!");
                }
            }
        }
    }

    // Find Best Selling Product
    public void findBestSellingProduct() throws SQLException {

        String query = "SELECT product_id, product_name, SUM(quantity) AS totalSold FROM sales GROUP BY product_id, product_name ORDER BY totalSold DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== BEST SELLING PRODUCT =====");

            if (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Total Quantity Sold: " + rs.getInt("totalSold"));

            } else {
                System.out.println("No Sales Records Found!");
            }
        }
    }

    // Monthly Sales Report
    public void generateMonthlySalesReport(int month, int year) throws SQLException {

        String query = "SELECT COUNT(*) AS totalSales, COALESCE(SUM(quantity),0) AS totalQuantity, COALESCE(SUM(total_amount),0) AS totalRevenue FROM sales WHERE MONTH(sale_date)=? AND YEAR(sale_date)=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, month);
            ps.setInt(2, year);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n===== MONTHLY SALES REPORT =====");
                    System.out.println("Month: " + month);
                    System.out.println("Year: " + year);
                    System.out.println("Total Sales: " + rs.getInt("totalSales"));
                    System.out.println("Total Quantity Sold: " + rs.getInt("totalQuantity"));
                    System.out.println("Total Revenue: Rs. " + rs.getDouble("totalRevenue"));
                }
            }
        }
    }
}
