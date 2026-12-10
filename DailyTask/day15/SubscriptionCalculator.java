
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Custom exception
class SubscriptionNotFoundException extends RuntimeException {
    SubscriptionNotFoundException(String message) {
        super(message);
    }
}

// Subscription model
class Subscription {
    int id;
    String customerName;
    LocalDate startDate;
    int durationMonths;
    int graceDays;

    Subscription(int id, String customerName,
                 LocalDate startDate, int durationMonths,
                 int graceDays) {

        this.id = id;
        this.customerName = customerName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.graceDays = graceDays;
    }
}

// Service class
class SubscriptionService {

    List<Subscription> subscriptions = new ArrayList<>();

    void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    // Return Optional instead of null
    Optional<Subscription> findById(int id) {

        return subscriptions.stream()
                .filter(s -> s.id == id)
                .findFirst();
    }
}

public class SubscriptionCalculator {

    public static void main(String[] args) {

        // 1. LocalDate - current date
        LocalDate today = LocalDate.now();

        System.out.println("Today: " + today);

        // 2. Create subscription
        Subscription subscription = new Subscription(
                101,
                "Santhiya",
                LocalDate.of(2026, 12, 1),
                3,
                7
        );

        // 3. Calculate expiry date
        LocalDate expiryDate = subscription.startDate
                .plusMonths(subscription.durationMonths);

        System.out.println("Expiry Date: " + expiryDate);

        // 4. Calculate grace period end date
        LocalDate graceEndDate = expiryDate
                .plusDays(subscription.graceDays);

        System.out.println("Grace End Date: " + graceEndDate);

        // 5. Calculate days remaining
        long daysRemaining = ChronoUnit.DAYS.between(
                today, expiryDate
        );

        System.out.println("Days Remaining: " + daysRemaining);

        // 6. Check subscription status
        if (today.isBefore(expiryDate)) {
            System.out.println("Subscription Active");
        } else if (!today.isAfter(graceEndDate)) {
            System.out.println("Grace Period");
        } else {
            System.out.println("Subscription Expired");
        }

        // 7. LocalDateTime
        LocalDateTime currentDateTime = LocalDateTime.now();

        System.out.println("\nCurrent Date Time: " + currentDateTime);

        // Add 2 hours
        LocalDateTime futureTime = currentDateTime.plusHours(2);

        System.out.println("After 2 Hours: " + futureTime);

        // 8. Duration - time-based difference
        LocalDateTime start = LocalDateTime.of(
                2026, 12, 2, 10, 0
        );

        LocalDateTime end = LocalDateTime.of(
                2026, 12, 2, 15, 30
        );

        Duration duration = Duration.between(start, end);

        System.out.println("\nDuration Hours: " + duration.toHours());
        System.out.println("Duration Minutes: " + duration.toMinutes());

        // 9. Period - date-based difference
        LocalDate date1 = LocalDate.of(2026, 1, 1);
        LocalDate date2 = LocalDate.of(2026, 4, 15);

        Period period = Period.between(date1, date2);

        System.out.println("\nYears: " + period.getYears());
        System.out.println("Months: " + period.getMonths());
        System.out.println("Days: " + period.getDays());

        // 10. DateTimeFormatter
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formattedDate = expiryDate.format(formatter);

        System.out.println("\nFormatted Expiry: " + formattedDate);

        // 11. ZonedDateTime - IST and UTC
        ZonedDateTime istTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime utcTime =
                istTime.withZoneSameInstant(ZoneId.of("UTC"));

        System.out.println("\nIST Time: " + istTime);
        System.out.println("UTC Time: " + utcTime);

        // 12. Optional examples

        // Optional.of()
        Optional<String> name = Optional.of("Santhiya");

        // Optional.ofNullable()
        String nullableValue = null;

        Optional<String> optionalValue =
                Optional.ofNullable(nullableValue);

        // Optional.empty()
        Optional<String> emptyValue = Optional.empty();

        // isPresent and ifPresent
        name.ifPresent(n -> System.out.println("\nName: " + n));

        // orElse
        String result1 = optionalValue.orElse("Default Name");

        System.out.println("orElse: " + result1);

        // orElseGet
        String result2 = optionalValue.orElseGet(
                () -> "Generated Name"
        );

        System.out.println("orElseGet: " + result2);

        // map
        Optional<Integer> length = name.map(String::length);

        System.out.println("Name Length: " + length.orElse(0));

        // flatMap
        Optional<String> upperName = name.flatMap(
                n -> Optional.of(n.toUpperCase())
        );

        System.out.println("Uppercase: " + upperName.orElse("Unknown"));

        // orElseThrow
        String value = name.orElseThrow(
                () -> new RuntimeException("Name not found")
        );

        System.out.println("Found: " + value);

        // 13. Optional in findById service

        SubscriptionService service = new SubscriptionService();

        service.addSubscription(subscription);

        // Existing ID
        Subscription found = service.findById(101)
                .orElseThrow(() ->
                    new SubscriptionNotFoundException(
                        "Subscription not found"
                    )
                );

        System.out.println("\nFound Customer: " + found.customerName);

        // Missing ID
        try {
            service.findById(999)
                    .orElseThrow(() ->
                        new SubscriptionNotFoundException(
                            "Subscription ID 999 not found"
                        )
                    );
        } catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
