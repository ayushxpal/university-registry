public class ThreadingDemo {
    // Shared variable in Heap memory
    private static int counter = 0;

    // Synchronized method: puts a lock so only 1 thread can increment at a time
    private static synchronized void safeIncrement() {
        counter++;
    }

    public static void main(String[] args) throws InterruptedException {
        // Thread 1: Increment counter 10,000 times
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                safeIncrement(); // Synchronized!
            }
        });

        // Thread 2: Increment counter 10,000 times
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                safeIncrement(); // Synchronized!
            }
        });

        // Start both threads simultaneously
        thread1.start();
        thread2.start();

        // Wait for both threads to finish execution
        thread1.join();
        thread2.join();

        // If there were no race condition, counter should be 20,000.
        // Let's see what the corrupted value actually is!
        System.out.println("Expected Counter: 20000");
        System.out.println("Actual Counter:   " + counter);
    }
}
