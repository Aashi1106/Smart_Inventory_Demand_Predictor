
package Smart_Inventory_Demand_Predictor;

public class ReorderManager {

    public void checkReorder(Product p) {

        System.out.println("\n--- Reorder Management ---");

        if (p.getStock() <= 10) {

            int reorderQuantity = 50 - p.getStock();

            System.out.println("Product: " + p.getName());
            System.out.println("Current Stock: " + p.getStock());
            System.out.println("Reorder Required!");
            System.out.println("Suggested Order Quantity: " + reorderQuantity);

        } else {

            System.out.println("No Reorder Required.");
        }
    }
}
