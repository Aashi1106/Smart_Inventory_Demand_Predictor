
package Smart_Inventory_Demand_Predictor;

import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrencySafetyDemo {

    // 1. Shared variable
    private int count = 0;

    // 2. Synchronized method
    public synchronized void increment() {
        count++;
    }

    // 3. Atomic variable
    private AtomicInteger safeCount = new AtomicInteger(0);

    public void atomicIncrement() {
        safeCount.incrementAndGet();
    }

    // 4. Visibility using volatile
    private volatile boolean running = true;

    public void stopThread() {
        running = false;
    }

    public void visibilityDemo() {

        Thread t = new Thread(() -> {

            while (running) {
                // Waiting for stop signal
            }

            System.out.println("Thread stopped!");
        });

        t.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        stopThread();
    }

    // 5. Race condition prevention
    public void synchronizationDemo() {

        count = 0;

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                increment();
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

        System.out.println("Synchronized Count: " + count);
    }

    // 6. Atomicity using AtomicInteger
    public void atomicityDemo() {

        safeCount.set(0);

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                atomicIncrement();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                atomicIncrement();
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

        System.out.println("Atomic Count: " + safeCount.get());
    }

    public void demonstrateAll() {

        synchronizationDemo();
        atomicityDemo();
        visibilityDemo();
    }
}
