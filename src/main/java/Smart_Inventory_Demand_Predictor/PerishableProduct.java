
package Smart_Inventory_Demand_Predictor;

public class PerishableProduct extends InventoryItem {

    private int expiryDays;

    public PerishableProduct(int id, String name,
                             double price, int expiryDays) {

        super(id, name, price);
        this.expiryDays = expiryDays;
    }

    @Override
    public void displayDetails() {

        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Expiry Days: " + expiryDays);
    }

    public void checkExpiry() {

        if (expiryDays <= 7) {
            System.out.println("Product is near expiry!");
        } else {
            System.out.println("Product is safe.");
        }
    }
}
