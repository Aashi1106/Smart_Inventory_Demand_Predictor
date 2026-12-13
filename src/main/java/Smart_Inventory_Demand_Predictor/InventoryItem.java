
package Smart_Inventory_Demand_Predictor;

// Abstract class
public abstract class InventoryItem {

    protected int id;
    protected String name;
    protected double price;

    // Constructor
    public InventoryItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Abstract method
    public abstract void displayDetails();

    // Concrete method
    public void showPrice() {
        System.out.println("Price: Rs. " + price);
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

