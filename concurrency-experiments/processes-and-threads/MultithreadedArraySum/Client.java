package MultithreadedArraySum;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        List<Integer> arr = new ArrayList<>();
        for (int i = 1; i <= 100000; i++) {
            arr.add(i);
        }

        // Step 1: find available cores
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Available Cores: " + cores);

        // Step 2: Create thread pool
        ExecutorService ex = Executors.newFixedThreadPool(cores);

        // Step 3: Divide array into chunks
        int chunkSize = arr.size() / cores;

        Future<Long>[] futures = new Future[cores];

        // step 4: Submit tasks
        for (int i = 0; i < cores; i++) {
            int start = i * chunkSize;

            //last chunk handles remainder elements
            int end = (i == cores - 1) ? arr.size() : (i + 1) * chunkSize;

            SumMultithreaded task = new SumMultithreaded(arr, start, end);
            futures[i] = ex.submit(task);
        }

        // Step 5: Collect results using get()
        long totalSum = 0L;

        for (int i = 0; i < cores; i++) {
            totalSum += futures[i].get();
        }

        System.out.println("Total Sum: " + totalSum);
        ex.shutdown();
    }
}
