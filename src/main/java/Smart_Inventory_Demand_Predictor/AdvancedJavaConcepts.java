
package Smart_Inventory_Demand_Predictor;

public class AdvancedJavaConcepts {

    // 1. Multidimensional Array
    public void use2DArray() {

        int[][] monthlySales = {
                {10, 20, 30},
                {15, 25, 35},
                {12, 22, 32}
        };

        System.out.println("\n--- MULTIDIMENSIONAL ARRAY ---");

        for (int i = 0; i < monthlySales.length; i++) {

            for (int j = 0; j < monthlySales[i].length; j++) {

                System.out.print(monthlySales[i][j] + " ");
            }

            System.out.println();
        }
    }

    // 2. String Immutability
    public void useString() {

        System.out.println("\n--- STRING IMMUTABILITY ---");

        String name = "Laptop";

        name.concat(" Product");

        System.out.println("Original String: " + name);

        name = name.concat(" Product");

        System.out.println("New String: " + name);
    }

    // 3. String Pool
    public void useStringPool() {

        System.out.println("\n--- STRING POOL ---");

        String s1 = "Inventory";
        String s2 = "Inventory";

        String s3 = new String("Inventory");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
    }

    // 4. StringBuffer
    public void useStringBuffer() {

        System.out.println("\n--- STRING BUFFER ---");

        StringBuffer report = new StringBuffer("Inventory");

        report.append(" Management");
        report.insert(0, "Smart ");

        System.out.println(report);

        report.reverse();

        System.out.println("Reversed: " + report);
    }

    // 5. Wrapper Classes
    public void useWrapperClasses() {

        System.out.println("\n--- WRAPPER CLASSES ---");

        int a = 10;

        Integer obj = a; // Autoboxing

        int b = obj; // Unboxing

        System.out.println("Integer Object: " + obj);
        System.out.println("Primitive Value: " + b);

        String price = "5000";

        int amount = Integer.parseInt(price);

        System.out.println("Converted Price: " + amount);
    }

    // 6. Checked Exception
    public void checkedException() {

        System.out.println("\n--- CHECKED EXCEPTION ---");

        try {

            java.io.FileReader reader =
                    new java.io.FileReader("inventory.txt");

            reader.close();

            System.out.println("File Read Successfully!");

        } catch (java.io.IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }
    }

    // 7. Unchecked Exception
    public void uncheckedException() {

        System.out.println("\n--- UNCHECKED EXCEPTION ---");

        try {

            int result = 10 / 0;

            System.out.println(result);

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");
        }
    }

    // 8. Exception Propagation
    public void firstMethod() throws Exception {

        secondMethod();
    }

    public void secondMethod() throws Exception {

        thirdMethod();
    }

    public void thirdMethod() throws Exception {

        throw new Exception("Inventory Processing Error");
    }

    public void demonstratePropagation() {

        System.out.println("\n--- EXCEPTION PROPAGATION ---");

        try {

            firstMethod();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // 9. Multi-catch
    public void useMultiCatch() {

        System.out.println("\n--- MULTI CATCH ---");

        try {

            int[] numbers = {10, 20, 30};

            System.out.println(numbers[5]);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // 10. Run all demonstrations
    public void demonstrateAll() {

        use2DArray();
        useString();
        useStringPool();
        useStringBuffer();
        useWrapperClasses();
        checkedException();
        uncheckedException();
        demonstratePropagation();
        useMultiCatch();
    }
}
