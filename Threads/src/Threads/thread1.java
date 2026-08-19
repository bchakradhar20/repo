package Threads;
import java.util.concurrent.*;

public class thread1 {
    public static void main(String[] args) {
        // Create a thread pool with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit Callable tasks using lambda
        Callable<Integer> task1 = () -> {
            int sum = 0;
            for (int i = 1; i <= 5; i++) {
                sum += i;
                Thread.sleep(500);
            }
            return sum; // returns 15
        };

        Callable<String> task2 = () -> {
            Thread.sleep(1000);
            return "Task 2 Completed!";
        };

        try {
            // Submit tasks and get Future objects
            Future<Integer> future1 = executor.submit(task1);
            Future<String> future2 = executor.submit(task2);

            // Retrieve results (blocking call)
            System.out.println("Result of Task 1: " + future1.get());
            System.out.println("Result of Task 2: " + future2.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}

