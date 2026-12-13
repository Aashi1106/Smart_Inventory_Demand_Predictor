
package Smart_Inventory_Demand_Predictor;

public interface Discountable {

    double calculateDiscount(double percentage);

    default void showDiscountMessage() {
        System.out.println("Discount applied successfully!");
    }
}
