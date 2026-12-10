
import java.util.concurrent.*;
import java.util.*;

public class PriceAggregator {

    // Simulate 3 slow suppliers
    static double fetchPrice(String supplier) throws Exception {
        System.out.println(supplier + " fetching price...");

        if (supplier.equals("Supplier 3")) {
            Thread.sleep(1500);
            throw new RuntimeException("Supplier 3 failed!");
        }

        Thread.sleep(2000);

        double price = switch (supplier) {
            case "Supplier 1" -> 1000.0;
            case "Supplier 2" -> 950.0;
            default -> 0.0;
        };

        System.out.println(supplier + " price: " + price);
        return price;
    }

    public static void main(String[] args) throws Exception {

        // 1. Sequential execution
        System.out.println("\n--- Sequential Execution ---");

        long start = System.currentTimeMillis();

        for (int i = 1; i <= 3; i++) {
            try {
                fetchPrice("Supplier " + i);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        long sequentialTime = System.currentTimeMillis() - start;
        System.out.println("Sequential time: " + sequentialTime + " ms");


        // 2. ExecutorService + Callable
        System.out.println("\n--- ExecutorService + Callable ---");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        start = System.currentTimeMillis();

        List<Callable<Double>> tasks = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            final int supplier = i;
            tasks.add(() -> fetchPrice("Supplier " + supplier));
        }

        List<Future<Double>> futures = executor.invokeAll(tasks);

        for (Future<Double> future : futures) {
            try {
                System.out.println("Price received: " + future.get());
            } catch (ExecutionException e) {
                System.out.println("Supplier failed: " + e.getCause().getMessage());
            }
        }

        long executorTime = System.currentTimeMillis() - start;
        System.out.println("ExecutorService time: " + executorTime + " ms");

        executor.shutdown();


        // 3. CompletableFuture + allOf
        System.out.println("\n--- CompletableFuture Execution ---");

        start = System.currentTimeMillis();

        CompletableFuture<Double> f1 =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier 1");
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                });

        CompletableFuture<Double> f2 =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier 2");
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                });

        CompletableFuture<Double> f3 =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier 3");
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                }).exceptionally(error -> {
                    System.out.println("Supplier 3 error handled: "
                            + error.getMessage());
                    return 0.0;
                });

        CompletableFuture<Void> all =
                CompletableFuture.allOf(f1, f2, f3);

        all.thenRun(() -> {
            double total = f1.join() + f2.join() + f3.join();
            System.out.println("Total available price: " + total);
        }).join();

        long asyncTime = System.currentTimeMillis() - start;

        System.out.println("CompletableFuture time: " + asyncTime + " ms");
    }
}
