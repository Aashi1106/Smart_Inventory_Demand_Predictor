
package Smart_Inventory_Demand_Predictor;

public class Product implements Comparable<Product> {

    // Encapsulation
    private int id;
    private String name;
    private double price;
    private int stock;

    // Constructor
    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Display Product
    public void display() {

        StringBuilder sb = new StringBuilder();

        sb.append("Product ID: ").append(id).append("\n");
        sb.append("Product Name: ").append(name).append("\n");
        sb.append("Price: ").append(price).append("\n");
        sb.append("Stock: ").append(stock);

        System.out.println(sb);
    }

    // Comparable: Sort products by price
    @Override
    public int compareTo(Product p) {
        return Double.compare(this.price, p.price);
    }

    // toString method
    @Override
    public String toString() {

        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }
}
