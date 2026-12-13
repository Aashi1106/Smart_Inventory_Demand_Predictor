package Smart_Inventory_Demand_Predictor;

import java.sql.SQLException;

public class DemandPredictor {
    public int predictDemand(int[] sales) {
        if (sales.length == 0) return 0;
        int total = 0;
        for (int sale : sales) total += sale;
        return total / sales.length;
    }

    public void displayPrediction(int[] sales) {
        int demand = predictDemand(sales);
        System.out.println("Predicted Future Demand: " + demand);
    }

    public void predictFromDatabase(int productId) throws SQLException {
        SalesDAO dao = new SalesDAO();
        int[] sales = dao.getSalesHistory(productId);
        if (sales.length == 0) {
            System.out.println("No Sales History Found!");
            return;
        }
        int total = 0;
        for (int sale : sales) total += sale;
        int average = total / sales.length;
        System.out.println("\n===== DEMAND PREDICTION =====");
        System.out.println("Product ID: " + productId);
        System.out.println("Total Sales: " + total);
        System.out.println("Number of Sales: " + sales.length);
        System.out.println("Predicted Future Demand: " + average);
    }
}
