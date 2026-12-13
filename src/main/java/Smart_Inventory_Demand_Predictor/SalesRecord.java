
package Smart_Inventory_Demand_Predictor;

import java.time.LocalDate;

public class SalesRecord {

    // Encapsulation
    private int productId;
    private String productName;
    private int quantity;
    private double totalAmount;
    private LocalDate saleDate;

    // Constructor
    public SalesRecord(int productId, String productName,
                       int quantity, double totalAmount) {

        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.saleDate = LocalDate.now();
    }

    // Getter methods
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    // Setter methods
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    // Display sale details
    public void displaySale() {

        StringBuilder sb = new StringBuilder();

        sb.append("\n===== SALES RECORD =====\n");
        sb.append("Product ID: ").append(productId).append("\n");
        sb.append("Product Name: ").append(productName).append("\n");
        sb.append("Quantity Sold: ").append(quantity).append("\n");
        sb.append("Total Amount: Rs. ").append(totalAmount).append("\n");
        sb.append("Sale Date: ").append(saleDate).append("\n");
        sb.append("========================");

        System.out.println(sb);
    }

    // Method overriding
    @Override
    public String toString() {
        return "SalesRecord{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", totalAmount=" + totalAmount +
                ", saleDate=" + saleDate +
                '}';
    }
}
