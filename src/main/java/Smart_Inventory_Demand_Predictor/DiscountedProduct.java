
package Smart_Inventory_Demand_Predictor;

public class DiscountedProduct extends Product implements Discountable {

    public DiscountedProduct(int id, String name,
                             double price, int stock) {

        super(id, name, price, stock);
    }

    @Override
    public double calculateDiscount(double percentage) {

        if (percentage < 0 || percentage > 100) {
            System.out.println("Invalid discount percentage!");
            return 0;
        }

        return getPrice() * percentage / 100;
    }

    public double getFinalPrice(double percentage) {

        double discount = calculateDiscount(percentage);

        return getPrice() - discount;
    }

    public void displayDiscountedPrice(double percentage) {

        showDiscountMessage();

        System.out.println("Original Price: " + getPrice());
        System.out.println("Discount: " + calculateDiscount(percentage));
        System.out.println("Final Price: " + getFinalPrice(percentage));
    }
}

