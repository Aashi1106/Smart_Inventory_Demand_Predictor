
package Smart_Inventory_Demand_Predictor;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class ProductAnalytics {

    // 1. Custom Functional Interface
    @FunctionalInterface
    interface ProductCheck {
        boolean check(Product p);
    }

    // Product data
    ArrayList<Product> products = new ArrayList<>();

    public ProductAnalytics() {

        products.add(new Product(1, "Laptop", 50000, 10));
        products.add(new Product(2, "Mouse", 500, 5));
        products.add(new Product(3, "Keyboard", 1000, 15));
        products.add(new Product(4, "Monitor", 12000, 8));
        products.add(new Product(5, "Printer", 8000, 20));
    }

    // 2. Lambda Expression
    public void useLambda() {

        System.out.println("\n--- LAMBDA EXPRESSION ---");

        products.forEach(p ->
                System.out.println(p.getName())
        );
    }

    // 3. Predicate Functional Interface
    public void usePredicate() {

        Predicate<Product> lowStock =
                p -> p.getStock() < 10;

        System.out.println("\n--- PREDICATE ---");

        for (Product p : products) {

            if (lowStock.test(p)) {
                System.out.println(p.getName());
            }
        }
    }

    // 4. Function Functional Interface
    public void useFunction() {

        Function<Product, String> getName =
                p -> p.getName();

        System.out.println("\n--- FUNCTION ---");

        for (Product p : products) {
            System.out.println(getName.apply(p));
        }
    }

    // 5. Consumer Functional Interface
    public void useConsumer() {

        Consumer<Product> display =
                p -> System.out.println(p.getName() + " " + p.getPrice());

        System.out.println("\n--- CONSUMER ---");

        products.forEach(display);
    }

    // 6. Custom Functional Interface
    public void useCustomInterface() {

        ProductCheck expensive =
                p -> p.getPrice() > 10000;

        System.out.println("\n--- CUSTOM FUNCTIONAL INTERFACE ---");

        for (Product p : products) {

            if (expensive.check(p)) {
                System.out.println(p.getName());
            }
        }
    }

    // 7. Stream filter()
    public void filterProducts() {

        System.out.println("\n--- FILTER ---");

        products.stream()
                .filter(p -> p.getStock() < 10)
                .forEach(p -> System.out.println(p.getName()));
    }

    // 8. Stream map()
    public void mapProducts() {

        System.out.println("\n--- MAP ---");

        List<String> names = products.stream()
                .map(p -> p.getName())
                .collect(Collectors.toList());

        System.out.println(names);
    }

    // 9. Stream sorted()
    public void sortProducts() {

        System.out.println("\n--- SORTED ---");

        products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));
    }

    // 10. Stream distinct()
    public void distinctProducts() {

        System.out.println("\n--- DISTINCT ---");

        products.stream()
                .map(p -> p.getName())
                .distinct()
                .forEach(System.out::println);
    }

    // 11. Stream limit()
    public void topProducts() {

        System.out.println("\n--- TOP 3 PRODUCTS ---");

        products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .limit(3)
                .forEach(p -> System.out.println(p.getName()));
    }

    // 12. Stream skip()
    public void skipProducts() {

        System.out.println("\n--- SKIP FIRST 2 PRODUCTS ---");

        products.stream()
                .skip(2)
                .forEach(p -> System.out.println(p.getName()));
    }

    // 13. Method Reference
    public void useMethodReference() {

        System.out.println("\n--- METHOD REFERENCE ---");

        products.stream()
                .map(Product::getName)
                .forEach(System.out::println);
    }

    // 14. Run all demonstrations
    public void demonstrateAnalytics() {

        useLambda();
        usePredicate();
        useFunction();
        useConsumer();
        useCustomInterface();

        filterProducts();
        mapProducts();
        sortProducts();
        distinctProducts();
        topProducts();
        skipProducts();
        useMethodReference();
    }
}
