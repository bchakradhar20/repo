package Threads;
public class thread {

    // Approach 1: implements Runnable (task separate from execution)
    static class MyRunnable implements Runnable {
        private final String taskName;

        MyRunnable(String taskName) {
            this.taskName = taskName;
        }

        @Override
        public void run() {
            System.out.println("[Runnable] Task: " + taskName +
                               " | Running on thread: " + Thread.currentThread().getName());
        }
    }

    // Approach 2: extends Thread (thread IS the task)
    static class MyThread extends Thread {
        private final String taskName;

        MyThread(String taskName) {
            this.taskName = taskName;
            setName("MyThread-" + taskName); // you can set thread properties here
        }

        @Override
        public void run() {
            System.out.println("[Thread]   Task: " + taskName +
                               " | Running on thread: " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // -------- Runnable example: same task can be run by multiple threads ----------
        MyRunnable runnableTask = new MyRunnable("Download-Job");
        Thread t1 = new Thread(runnableTask, "Worker-1");
        Thread t2 = new Thread(runnableTask, "Worker-2"); // reuse the same Runnable

        t1.start();
        t2.start();

        // -------- Thread subclass example: each instance is its own thread ----------
        MyThread th1 = new MyThread("Process-Job-A");
        MyThread th2 = new MyThread("Process-Job-B");

        th1.start();
        th2.start();

        // Wait for all to finish (optional, for clean demo output)
        t1.join();
        t2.join();
        th1.join();
        th2.join();

        System.out.println("Demo complete.");
    }
}
