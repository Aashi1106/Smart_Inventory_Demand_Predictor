
package Smart_Inventory_Demand_Predictor;

import java.util.*;

public class CollectionManager {

    // 1. ArrayList
    public void useArrayList() {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1, "Laptop", 50000, 10));
        products.add(new Product(2, "Mouse", 500, 20));
        products.add(new Product(3, "Keyboard", 1000, 15));

        System.out.println("\n--- ARRAYLIST ---");

        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // 2. LinkedList
    public void useLinkedList() {

        LinkedList<String> sales = new LinkedList<>();

        sales.add("Laptop Sold");
        sales.add("Mouse Sold");
        sales.addFirst("Urgent Sale");
        sales.addLast("Keyboard Sold");

        System.out.println("\n--- LINKEDLIST ---");
        System.out.println(sales);
    }

    // 3. HashSet
    public void useHashSet() {

        HashSet<Integer> ids = new HashSet<>();

        ids.add(101);
        ids.add(102);
        ids.add(101);

        System.out.println("\n--- HASHSET ---");
        System.out.println(ids);
    }

    // 4. LinkedHashSet
    public void useLinkedHashSet() {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        names.add("Laptop");
        names.add("Mouse");
        names.add("Keyboard");

        System.out.println("\n--- LINKEDHASHSET ---");
        System.out.println(names);
    }

    // 5. TreeSet
    public void useTreeSet() {

        TreeSet<String> names = new TreeSet<>();

        names.add("Mouse");
        names.add("Laptop");
        names.add("Keyboard");

        System.out.println("\n--- TREESET ---");
        System.out.println(names);
    }

    // 6. HashMap
    public void useHashMap() {

        HashMap<Integer, String> products = new HashMap<>();

        products.put(1, "Laptop");
        products.put(2, "Mouse");
        products.put(3, "Keyboard");

        System.out.println("\n--- HASHMAP ---");

        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // 7. LinkedHashMap
    public void useLinkedHashMap() {

        LinkedHashMap<Integer, String> products = new LinkedHashMap<>();

        products.put(1, "Laptop");
        products.put(2, "Mouse");
        products.put(3, "Keyboard");

        System.out.println("\n--- LINKEDHASHMAP ---");
        System.out.println(products);
    }

    // 8. TreeMap
    public void useTreeMap() {

        TreeMap<Integer, String> products = new TreeMap<>();

        products.put(3, "Keyboard");
        products.put(1, "Laptop");
        products.put(2, "Mouse");

        System.out.println("\n--- TREEMAP ---");
        System.out.println(products);
    }

    // 9. Queue
    public void useQueue() {

        Queue<String> orders = new LinkedList<>();

        orders.add("Order 1");
        orders.add("Order 2");
        orders.add("Order 3");

        System.out.println("\n--- QUEUE ---");
        System.out.println("Front: " + orders.peek());

        System.out.println("Processed: " + orders.poll());
        System.out.println(orders);
    }

    // 10. Deque
    public void useDeque() {

        Deque<String> activities = new ArrayDeque<>();

        activities.addFirst("Product Added");
        activities.addLast("Product Sold");

        System.out.println("\n--- DEQUE ---");
        System.out.println(activities);

        System.out.println(activities.removeFirst());
    }

    // 11. PriorityQueue
    public void usePriorityQueue() {

        PriorityQueue<Integer> stock = new PriorityQueue<>();

        stock.add(20);
        stock.add(5);
        stock.add(10);

        System.out.println("\n--- PRIORITY QUEUE ---");

        while (!stock.isEmpty()) {
            System.out.println(stock.poll());
        }
    }

    // 12. Iterator
    public void useIterator() {

        ArrayList<String> products = new ArrayList<>();

        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");

        Iterator<String> it = products.iterator();

        System.out.println("\n--- ITERATOR ---");

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    // 13. ListIterator
    public void useListIterator() {

        ArrayList<String> products = new ArrayList<>();

        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");

        ListIterator<String> it = products.listIterator();

        System.out.println("\n--- LISTITERATOR FORWARD ---");

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("--- LISTITERATOR BACKWARD ---");

        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }

    // 14. Comparator and Sorting
    public void sortProducts() {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1, "Laptop", 50000, 10));
        products.add(new Product(2, "Mouse", 500, 20));
        products.add(new Product(3, "Keyboard", 1000, 15));

        // Sort by price
        Collections.sort(products,
                Comparator.comparingDouble(Product::getPrice));

        System.out.println("\n--- SORTED BY PRICE ---");

        for (Product p : products) {
            System.out.println(p.getName() + " : " + p.getPrice());
        }

        // Sort by name
        Collections.sort(products,
                Comparator.comparing(Product::getName));

        System.out.println("\n--- SORTED BY NAME ---");

        for (Product p : products) {
            System.out.println(p.getName());
        }

        // Reverse order
        Collections.reverse(products);

        System.out.println("\n--- REVERSED ORDER ---");

        for (Product p : products) {
            System.out.println(p.getName());
        }
    }

    // Run all demonstrations
    public void demonstrateCollections() {

        useArrayList();
        useLinkedList();
        useHashSet();
        useLinkedHashSet();
        useTreeSet();
        useHashMap();
        useLinkedHashMap();
        useTreeMap();
        useQueue();
        useDeque();
        usePriorityQueue();
        useIterator();
        useListIterator();
        sortProducts();
    }
}
