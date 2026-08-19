package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class q3 {
    public static void main(String[] args) {

        // Create a thread pool with 3 threads
        ExecutorService pool = Executors.newFixedThreadPool(3);

        // Submit 10 tasks
        for (int i = 1; i <= 10; i++) {
            int taskId = i;
            pool.submit(() -> {
                System.out.println(Thread.currentThread().getName() +
                                   " is executing task " + taskId);
                try { Thread.sleep(5000); 
                } 
                catch (Exception e) {}
            });
        }

        pool.shutdown(); // No more tasks allowed
    }
}