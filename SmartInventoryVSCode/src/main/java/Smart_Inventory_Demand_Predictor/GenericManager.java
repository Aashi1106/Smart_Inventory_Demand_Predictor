
package Smart_Inventory_Demand_Predictor;

import java.util.ArrayList;

public class GenericManager<T> {

    private T data;

    // No-argument constructor
    public GenericManager() {
        this.data = null;
    }

    // Parameterized constructor
    public GenericManager(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    // Generic method
    public <E> void display(E value) {
        System.out.println("Value: " + value);
    }

    // Bounded generic method
    public <N extends Number> double calculateSquare(N number) {
        return number.doubleValue() * number.doubleValue();
    }

    // Upper bounded wildcard
    public void displayNumbers(ArrayList<? extends Number> list) {

        System.out.println("\n--- UPPER BOUNDED WILDCARD ---");

        for (Number n : list) {
            System.out.println(n);
        }
    }

    // Lower bounded wildcard
    public void addNumbers(ArrayList<? super Integer> list) {

        System.out.println("\n--- LOWER BOUNDED WILDCARD ---");

        list.add(100);
        list.add(200);

        System.out.println(list);
    }

    // Unbounded wildcard
    public void displayList(ArrayList<?> list) {

        System.out.println("\n--- UNBOUNDED WILDCARD ---");

        for (Object item : list) {
            System.out.println(item);
        }
    }

    // Demonstration
    public void demonstrateGenerics() {

        System.out.println("\n--- GENERIC CLASS ---");

        GenericManager<String> name =
                new GenericManager<>("Laptop");

        GenericManager<Integer> id =
                new GenericManager<>(101);

        System.out.println(name.getData());
        System.out.println(id.getData());

        // Diamond operator
        ArrayList<String> products = new ArrayList<>();

        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");

        System.out.println("\n--- DIAMOND OPERATOR ---");
        System.out.println(products);

        // Generic method
        display("Inventory System");
        display(500);

        // Bounded generic
        System.out.println("\n--- BOUNDED GENERIC ---");
        System.out.println(calculateSquare(5));

        // Upper bounded wildcard
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        displayNumbers(numbers);

        // Lower bounded wildcard
        ArrayList<Number> values = new ArrayList<>();

        addNumbers(values);

        // Unbounded wildcard
        displayList(products);
    }
}
