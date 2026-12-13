
package Smart_Inventory_Demand_Predictor;

import java.io.*;
import java.util.*;

public class CSVManager {

    // 1. Write products into CSV using FileWriter
    public void exportProducts(ArrayList<Product> products,
                               String fileName) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            writer.write("ID,Name,Price,Stock");
            writer.newLine();

            for (Product p : products) {

                writer.write(
                        p.getId() + "," +
                                p.getName() + "," +
                                p.getPrice() + "," +
                                p.getStock()
                );

                writer.newLine();
            }

            System.out.println("CSV Export Successful!");

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    // 2. Read CSV using FileReader and BufferedReader
    public ArrayList<Product> importProducts(String fileName) {

        ArrayList<Product> products = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                StringTokenizer st = new StringTokenizer(line, ",");

                if (st.countTokens() != 4) {
                    System.out.println("Invalid CSV Row: " + line);
                    continue;
                }

                try {

                    int id = Integer.parseInt(st.nextToken().trim());
                    String name = st.nextToken().trim();
                    double price = Double.parseDouble(st.nextToken().trim());
                    int stock = Integer.parseInt(st.nextToken().trim());

                    // Input validation
                    if (id <= 0 || name.isEmpty()
                            || price <= 0 || stock < 0) {

                        System.out.println("Invalid Product: " + line);
                        continue;
                    }

                    Product p = new Product(id, name, price, stock);

                    products.add(p);

                } catch (NumberFormatException e) {

                    System.out.println("Invalid Number: " + line);
                }
            }

            System.out.println("CSV Import Successful!");

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }

        return products;
    }

    // 3. Display imported products using Iterator
    public void displayProducts(ArrayList<Product> products) {

        Iterator<Product> it = products.iterator();

        while (it.hasNext()) {
            it.next().display();
            System.out.println("----------------");
        }
    }

    // 4. Sort products using Comparable
    public void sortProducts(ArrayList<Product> products) {

        Collections.sort(products);

        System.out.println("Products Sorted by Price:");

        displayProducts(products);
    }

    // 5. Write text file using FileWriter
    public void writeTextFile(String fileName, String data) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write(data);

            System.out.println("Text File Written Successfully!");

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 6. Read text file using FileReader
    public void readTextFile(String fileName) {

        try (FileReader reader = new FileReader(fileName)) {

            int ch;

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 7. Byte stream: Write using FileOutputStream
    public void writeByteFile(String fileName, String data) {

        try (FileOutputStream out =
                     new FileOutputStream(fileName)) {

            out.write(data.getBytes());

            System.out.println("Byte File Written!");

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 8. Byte stream: Read using FileInputStream
    public void readByteFile(String fileName) {

        try (FileInputStream in =
                     new FileInputStream(fileName)) {

            int data;

            while ((data = in.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 9. Copy file using byte streams
    public void copyFile(String source, String destination) {

        try (FileInputStream in = new FileInputStream(source);
             FileOutputStream out = new FileOutputStream(destination)) {

            int data;

            while ((data = in.read()) != -1) {
                out.write(data);
            }

            System.out.println("File Copied Successfully!");

        } catch (IOException e) {

            System.out.println("Copy Error: " + e.getMessage());
        }
    }
}
