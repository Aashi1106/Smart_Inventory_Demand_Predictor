
package Smart_Inventory_Demand_Predictor;

public class ThreadManager {

    // Shared stock variable
    private int stock = 100;

    // 1. Thread class
    class StockThread extends Thread {

        public void run() {

            System.out.println("Stock Thread Running");

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted");
                Thread.currentThread().interrupt();
            }

            System.out.println("Stock Thread Finished");
        }
    }

    // 2. Runnable interface
    class SalesTask implements Runnable {

        public void run() {
            System.out.println("Sales Task Running");
        }
    }

    // 3. Synchronized method
    public synchronized void sellStock() {

        if (stock > 0) {
            stock--;
            System.out.println(
                    Thread.currentThread().getName()
                            + " Remaining Stock: " + stock
            );
        }
    }

    // 4. Synchronized block
    public void updateStock() {

        synchronized (this) {
            stock++;
            System.out.println("Stock Updated: " + stock);
        }
    }

    // 5. Race condition demonstration
    public void demonstrateRaceCondition() {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                stock--;
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                stock--;
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Stock after concurrent updates: " + stock);
    }

    // 6. Daemon thread and priority
    public void demonstrateDaemonThread() {

        Thread t = new Thread(() -> {

            while (!Thread.currentThread().isInterrupted()) {

                System.out.println("Monitoring Inventory...");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        t.setDaemon(true);
        t.setPriority(Thread.MIN_PRIORITY);
        t.start();

        System.out.println("Daemon Thread Started");
    }

    // 7. Thread lifecycle and interrupt
    public void demonstrateThreadLifecycle() {

        Thread t = new Thread(() -> {

            System.out.println("Thread is Running");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted");
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("Before Start: " + t.getState());

        t.start();

        System.out.println("After Start: " + t.getState());

        t.interrupt();

        try {
            t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("After Completion: " + t.getState());
    }

    // 8. Producer Consumer using wait and notify
    class OrderManager {

        private boolean orderAvailable = false;

        public synchronized void produce() {

            try {
                while (orderAvailable) {
                    wait();
                }

                System.out.println("Order Produced");
                orderAvailable = true;

                notifyAll();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        public synchronized void consume() {

            try {
                while (!orderAvailable) {
                    wait();
                }

                System.out.println("Order Consumed");
                orderAvailable = false;

                notifyAll();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // 9. Run all demonstrations
    public void demonstrateMultithreading() {

        System.out.println("\n--- THREAD CLASS ---");

        StockThread t1 = new StockThread();
        t1.start();

        System.out.println("\n--- RUNNABLE ---");

        Thread t2 = new Thread(new SalesTask());
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n--- SYNCHRONIZATION ---");

        Thread t3 = new Thread(() -> sellStock());
        Thread t4 = new Thread(() -> sellStock());

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        updateStock();

        System.out.println("\n--- THREAD LIFECYCLE ---");
        demonstrateThreadLifecycle();

        System.out.println("\n--- PRODUCER CONSUMER ---");

        OrderManager manager = new OrderManager();

        Thread producer = new Thread(() -> manager.produce());
        Thread consumer = new Thread(() -> manager.consume());

        consumer.start();
        producer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\n--- DAEMON THREAD ---");
        demonstrateDaemonThread();
    }
}
