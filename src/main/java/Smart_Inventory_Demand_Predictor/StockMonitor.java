
package Smart_Inventory_Demand_Predictor;

public class StockMonitor {

    public void checkStock(Product p) {

        System.out.println("\n--- Stock Monitoring ---");
        System.out.println("Product Name: " + p.getName());
        System.out.println("Available Stock: " + p.getStock());

        if (p.getStock() == 0) {
            System.out.println("OUT OF STOCK! Please restock immediately.");
        }
        else if (p.getStock() <= 10) {
            System.out.println("WARNING: LOW STOCK!");
            System.out.println("Please reorder " + p.getName());
        }
        else {
            System.out.println("Stock is sufficient.");
        }
    }
}
