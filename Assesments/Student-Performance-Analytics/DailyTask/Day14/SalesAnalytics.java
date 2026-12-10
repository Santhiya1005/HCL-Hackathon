import java.util.*;
import java.util.stream.*;
import java.util.concurrent.TimeUnit;

class Order {
    int orderId;
    String customer;
    String category;
    String status;
    double amount;
    List<String> products;

    Order(int orderId, String customer, String category,
          String status, double amount, List<String> products) {

        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.status = status;
        this.amount = amount;
        this.products = products;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public String getCustomer() {
        return customer;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getProducts() {
        return products;
    }
}

public class SalesAnalytics {

    public static void main(String[] args) {

        // 1. Creating a list of orders
        List<Order> orders = Arrays.asList(
            new Order(1, "Santhiya", "Electronics", "Delivered",
                    50000, Arrays.asList("Laptop", "Mouse")),

            new Order(2, "Arun", "Clothing", "Pending",
                    3000, Arrays.asList("Shirt", "Jeans")),

            new Order(3, "Santhiya", "Electronics", "Delivered",
                    25000, Arrays.asList("Mobile", "Headphones")),

            new Order(4, "Priya", "Food", "Cancelled",
                    1500, Arrays.asList("Rice", "Oil")),

            new Order(5, "Arun", "Clothing", "Delivered",
                    5000, Arrays.asList("Shoes", "Shirt")),

            new Order(6, "Priya", "Electronics", "Pending",
                    40000, Arrays.asList("Laptop", "Keyboard"))
        );

        // 2. Total revenue
        double totalRevenue = orders.stream()
                .mapToDouble(Order::getAmount)
                .sum();

        System.out.println("Total Revenue: " + totalRevenue);

        // 3. Revenue by category - groupingBy + summingDouble
        Map<String, Double> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(
                    Order::getCategory,
                    Collectors.summingDouble(Order::getAmount)
                ));

        System.out.println("\nRevenue By Category:");
        revenueByCategory.forEach((k, v) ->
                System.out.println(k + " : " + v));

        // 4. Top 3 customers by total spending
        Map<String, Double> customerSpending = orders.stream()
                .collect(Collectors.groupingBy(
                    Order::getCustomer,
                    Collectors.summingDouble(Order::getAmount)
                ));

        System.out.println("\nTop 3 Customers:");
        customerSpending.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue()
                        .reversed())
                .limit(3)
                .forEach(System.out::println);

        // 5. Partition orders by status
        Map<Boolean, List<Order>> partitioned = orders.stream()
                .collect(Collectors.partitioningBy(
                    o -> o.getStatus().equals("Delivered")
                ));

        System.out.println("\nDelivered Orders:");
        partitioned.get(true).forEach(o ->
                System.out.println(o.orderId));

        System.out.println("Not Delivered Orders:");
        partitioned.get(false).forEach(o ->
                System.out.println(o.orderId));

        // 6. Average basket size (average order amount)
        double averageBasket = orders.stream()
                .collect(Collectors.averagingDouble(Order::getAmount));

        System.out.println("\nAverage Basket: " + averageBasket);

        // 7. Product list using flatMap + distinct + joining
        String products = orders.stream()
                .flatMap(o -> o.getProducts().stream())
                .distinct()
                .collect(Collectors.joining(", "));

        System.out.println("\nUnique Products: " + products);

        // 8. Filter orders above 10000
        System.out.println("\nHigh Value Orders:");
        orders.stream()
                .filter(o -> o.getAmount() > 10000)
                .forEach(o -> System.out.println(o.orderId));

        // 9. Map - extract customer names
        List<String> customers = orders.stream()
                .map(Order::getCustomer)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("\nCustomers: " + customers);

        // 10. Sorted - sort by amount
        System.out.println("\nSorted Orders:");
        orders.stream()
                .sorted(Comparator.comparingDouble(Order::getAmount))
                .forEach(o -> System.out.println(o.amount));

        // 11. Reduce - calculate total using reduce
        double total = orders.stream()
                .map(Order::getAmount)
                .reduce(0.0, Double::sum);

        System.out.println("\nReduce Total: " + total);

        // 12. Count
        long count = orders.stream()
                .filter(o -> o.getStatus().equals("Delivered"))
                .count();

        System.out.println("\nDelivered Count: " + count);

        // 13. anyMatch
        boolean hasHighValue = orders.stream()
                .anyMatch(o -> o.getAmount() > 40000);

        System.out.println("\nHas High Value Order: " + hasHighValue);

        // 14. toMap
        Map<Integer, Double> orderMap = orders.stream()
                .collect(Collectors.toMap(
                    o -> o.orderId,
                    Order::getAmount
                ));

        System.out.println("\nOrder Map: " + orderMap);

        // 15. summarizingDouble
        DoubleSummaryStatistics stats = orders.stream()
                .collect(Collectors.summarizingDouble(Order::getAmount));

        System.out.println("\nStatistics:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());

        // 16. Sequential vs Parallel stream
        long start = System.nanoTime();

        double sequentialResult = orders.stream()
                .mapToDouble(o -> Math.sqrt(o.getAmount()))
                .sum();

        long sequentialTime = System.nanoTime() - start;

        start = System.nanoTime();

        double parallelResult = orders.parallelStream()
                .mapToDouble(o -> Math.sqrt(o.getAmount()))
                .sum();

        long parallelTime = System.nanoTime() - start;

        System.out.println("\nSequential Result: " + sequentialResult);
        System.out.println("Parallel Result: " + parallelResult);
        System.out.println("Sequential Time: " + sequentialTime);
        System.out.println("Parallel Time: " + parallelTime);
    }
}
