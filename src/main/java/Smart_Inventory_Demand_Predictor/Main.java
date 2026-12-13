
package Smart_Inventory_Demand_Predictor;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid Input! Please enter numbers only.");
            sc.next();
        }
        return sc.nextInt();
    }

    public static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Invalid Input! Please enter a valid number.");
            sc.next();
        }
        return sc.nextDouble();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductDAO dao = new ProductDAO();
        InventoryManager manager = new InventoryManager();
        DemandPredictor predictor = new DemandPredictor();

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("   SMART INVENTORY DEMAND PREDICTOR");
            System.out.println("========================================");
            System.out.println("1. Inventory Management");
            System.out.println("2. Stock Management");
            System.out.println("3. Sales Management");
            System.out.println("4. Demand Prediction");
            System.out.println("5. Reports & Analytics");
            System.out.println("6. Java Concepts Demonstration");
            System.out.println("7. Exit");
            System.out.print("\nEnter your choice: ");

            choice = readInt(sc);

            try {
                switch (choice) {
                    case 1 -> inventoryMenu(sc, dao, manager);
                    case 2 -> stockMenu(sc, dao, manager);
                    case 3 -> salesMenu(sc, manager);
                    case 4 -> demandMenu(sc, predictor);
                    case 5 -> reportsMenu(sc);
                    case 6 -> javaConceptsMenu(sc);
                    case 7 -> System.out.println("Thank you for using Smart Inventory!");
                    default -> System.out.println("Invalid Choice!");
                }

            } catch (DuplicateProductException e) {
                System.out.println("Product Error: " + e.getMessage());

            } catch (ProductNotFoundException e) {
                System.out.println("Product Error: " + e.getMessage());

            } catch (InsufficientStockException e) {
                System.out.println("Stock Error: " + e.getMessage());

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 7);

        sc.close();
    }

    // INVENTORY MENU
    public static void inventoryMenu(
            Scanner sc, ProductDAO dao, InventoryManager manager
    ) throws Exception {

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Product ID: ");
                    int id = readInt(sc);

                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = readDouble(sc);

                    System.out.print("Enter Stock: ");
                    int stock = readInt(sc);

                    if (id <= 0 || name.trim().isEmpty()
                            || price <= 0 || stock < 0) {
                        System.out.println("Invalid Product Details!");
                    } else {
                        Product p = new Product(id, name, price, stock);
                        manager.addProduct(p);
                        new StockMonitor().checkStock(p);
                        new ReorderManager().checkReorder(p);
                    }
                }

                case 2 -> dao.viewProducts();

                case 3 -> {
                    System.out.print("Enter Product ID: ");
                    Product found = manager.searchProduct(readInt(sc));

                    if (found != null) {
                        found.display();
                    }
                }

                case 4 -> {
                    System.out.print("Enter Product ID: ");
                    int id = readInt(sc);

                    System.out.print("Enter New Name: ");
                    String name = sc.next();

                    System.out.print("Enter New Price: ");
                    double price = readDouble(sc);

                    System.out.print("Enter New Stock: ");
                    int stock = readInt(sc);

                    if (name.trim().isEmpty() || price <= 0 || stock < 0) {
                        System.out.println("Invalid Product Details!");
                    } else {
                        dao.updateProduct(new Product(id, name, price, stock));
                    }
                }

                case 5 -> {
                    System.out.print("Enter Product ID: ");
                    manager.deleteProduct(readInt(sc));
                }

                case 6 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    // STOCK MENU
    public static void stockMenu(
            Scanner sc, ProductDAO dao, InventoryManager manager
    ) throws Exception {

        int choice;

        do {
            System.out.println("\n===== STOCK MANAGEMENT =====");
            System.out.println("1. View Low Stock Products");
            System.out.println("2. Check Product Stock");
            System.out.println("3. Reorder Suggestions");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {
                case 1 -> dao.viewLowStockProducts();

                case 2 -> {
                    System.out.print("Enter Product ID: ");
                    Product p = manager.searchProduct(readInt(sc));

                    if (p != null) {
                        new StockMonitor().checkStock(p);
                    }
                }

                case 3 -> {
                    System.out.print("Enter Product ID: ");
                    Product p = manager.searchProduct(readInt(sc));

                    if (p != null) {
                        new ReorderManager().checkReorder(p);
                    }
                }

                case 4 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    // SALES MENU
    public static void salesMenu(
            Scanner sc, InventoryManager manager
    ) throws Exception {

        int choice;

        do {
            System.out.println("\n===== SALES MANAGEMENT =====");
            System.out.println("1. Sell Product");
            System.out.println("2. View Sales History");
            System.out.println("3. Search Sales by Date");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Product ID: ");
                    int productId = readInt(sc);

                    System.out.print("Enter Quantity to Sell: ");
                    int quantity = readInt(sc);

                    manager.sellProduct(productId, quantity);
                }

                case 2 -> {
                    System.out.print("Enter Product ID: ");
                    int id = readInt(sc);

                    int[] history = new SalesDAO().getSalesHistory(id);

                    if (history.length == 0) {
                        System.out.println("No Sales History Found!");
                    } else {
                        System.out.println("\n===== SALES HISTORY =====");

                        int total = 0;

                        for (int sale : history) {
                            System.out.println("Quantity Sold: " + sale);
                            total += sale;
                        }

                        System.out.println("Total Quantity Sold: " + total);
                    }
                }

                case 3 -> {
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    new SalesDAO().searchSalesByDate(sc.next());
                }

                case 4 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    // DEMAND MENU
    public static void demandMenu(
            Scanner sc, DemandPredictor predictor
    ) throws Exception {

        int choice;

        do {
            System.out.println("\n===== DEMAND PREDICTION =====");
            System.out.println("1. Predict Product Demand");
            System.out.println("2. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Product ID: ");
                    predictor.predictFromDatabase(readInt(sc));
                }

                case 2 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 2);
    }

    // REPORTS MENU
    public static void reportsMenu(Scanner sc) throws Exception {

        int choice;

        do {
            System.out.println("\n===== REPORTS & ANALYTICS =====");
            System.out.println("1. Generate Inventory Report");
            System.out.println("2. Export Inventory Report to File");
            System.out.println("3. Generate Sales Report");
            System.out.println("4. Product-wise Sales Analysis");
            System.out.println("5. Export Sales Report to File");
            System.out.println("6. Best Selling Product");
            System.out.println("7. Monthly Sales Report");
            System.out.println("8. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {
                case 1 -> new ReportGenerator().generateReport();
                case 2 -> new FileManager().saveReport();
                case 3 -> new SalesDAO().generateSalesReport();
                case 4 -> new SalesDAO().productWiseSalesAnalysis();
                case 5 -> new SalesFileManager().exportSalesReport();
                case 6 -> new SalesDAO().findBestSellingProduct();

                case 7 -> {
                    System.out.print("Enter Month (1-12): ");
                    int month = readInt(sc);

                    System.out.print("Enter Year: ");
                    int year = readInt(sc);

                    if (month < 1 || month > 12 || year < 1) {
                        System.out.println("Invalid month or year!");
                    } else {
                        new SalesDAO().generateMonthlySalesReport(month, year);
                    }
                }

                case 8 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }

    // JAVA CONCEPTS MENU
    public static void javaConceptsMenu(Scanner sc) {

        int choice;

        do {
            System.out.println("\n===== JAVA CONCEPTS DEMONSTRATION =====");
            System.out.println("1. Advanced Java Concepts");
            System.out.println("2. Concurrency Concepts");
            System.out.println("3. Collections Demonstration");
            System.out.println("4. Lambda and Streams");
            System.out.println("5. Generics");
            System.out.println("6. CSV and File Handling");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {
                case 1 ->
                        new AdvancedJavaConcepts().demonstrateAll();

                case 2 ->
                        new ConcurrencySafetyDemo().demonstrateAll();

                case 3 ->
                        new CollectionManager().demonstrateCollections();

                case 4 ->
                        new ProductAnalytics().demonstrateAnalytics();

                case 5 ->
                        new GenericManager().demonstrateGenerics();

                case 6 ->
                        System.out.println("Use CSVManager methods with your product list.");

                case 7 ->
                        System.out.println("Returning to Main Menu...");

                default ->
                        System.out.println("Invalid Choice!");
            }

        } while (choice != 7);
    }
}
