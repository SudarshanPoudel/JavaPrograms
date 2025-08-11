public class ThreadExample {

    public static void main(String[] args) throws InterruptedException {
        Runnable task1 = new Task1();
        Runnable task2 = new Task2();

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        System.out.println("Starting threads...");
        t1.start();
        t2.start();

        // Wait for all threads to finish
        t1.join();
        t2.join();

        System.out.println("All threads completed.");
    }

    private static final Object lock = new Object();

    static class Task1 implements Runnable {
        public void run() {
            synchronized (lock) {
                try {
                    Thread.sleep(200);
                    System.out.println("Task 1 Completed");
                } catch (InterruptedException e) {
                }
            
            }
        }
    }

    static class Task2 implements Runnable {
        public void run() {
            synchronized (lock) {
                try {
                    Thread.sleep(400);
                    System.out.println("Task 2 Completed");
                } catch (InterruptedException e) {
                }
            
            }
        }
    }
}
