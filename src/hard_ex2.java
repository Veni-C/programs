//Requirements:
//- Ignore cancelled transactions.
//- Calculate total spending per customer.
//- Find the customer with the highest spending.
//- Find the highest-selling product in each category.
//- Identify customers who purchased from at least 3 different categories.
//- Find customers who haven't purchased anything in the last 90 days.
//- Calculate monthly revenue.
//- Find duplicate transactions.
import java.util.*;
import java.util.stream.*;
import java.time.*;
import java.util.function.*;

class Transaction {
    int id, customer_id;
    String product, category, status;
    double amount;
    LocalDate date;

    Transaction(int id, int customer_id, String product,
                String category, double amount,
                LocalDate date, String status) {
        this.id = id;
        this.customer_id = customer_id;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public String toString() {
        return id + " " + customer_id + " " + product;
    }
}

public class hard_ex2 {

    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
                new Transaction(1, 101, "P101", "Electronics", 50000,
                        LocalDate.of(2026, 12, 6), "SUCCESS"),

                new Transaction(2, 102, "P102", "Clothing", 3000,
                        LocalDate.of(2026, 12, 1), "SUCCESS"),

                new Transaction(3, 101, "P103", "Electronics", 25000,
                        LocalDate.of(2026, 11, 26), "SUCCESS"),

                new Transaction(4, 103, "P104", "Furniture", 40000,
                        LocalDate.of(2026, 11, 21), "SUCCESS"),

                new Transaction(5, 102, "P105", "Clothing", 5000,
                        LocalDate.of(2026, 11, 11), "SUCCESS")
        );
        Predicate<Transaction> check =
                t -> !t.status.equals("CANCELLED");
        List<Transaction> valid = transactions.stream()
                .filter(check)
                .collect(Collectors.toList());
        System.out.println( valid);
            Map<Integer, Double> spending = valid.stream()
                .collect(Collectors.groupingBy(
                        t -> t.customer_id,
                            Collectors.summingDouble(t -> t.amount)));
        System.out.println( spending);
        Map.Entry<Integer, Double> highest_customer =
                spending.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .orElse(null);
        System.out.println(highest_customer);
        Map<String, String> top_product = valid.stream()
                .collect(Collectors.groupingBy(
                        t -> t.category,
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(
                                        t -> t.product,
                                        Collectors.summingDouble(t -> t.amount)),
                                p -> p.entrySet().stream()
                                        .max(Map.Entry.comparingByValue())
                                        .map(e -> e.getKey())
                                        .orElse(null))));
        System.out.println( top_product);

        Map<Integer, Long> multi_category = valid.stream()
                .collect(Collectors.groupingBy(
                        t -> t.customer_id,
                        Collectors.mapping(
                                t -> t.category,
                                Collectors.toSet()
                        )
                ))
                .entrySet().stream()
                .filter(e -> e.getValue().size() >= 3)
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> (long) e.getValue().size()));

        System.out.println(multi_category);
        LocalDate cutoff = LocalDate.now().minusDays(90);

        Set<Integer> all_customers = transactions.stream()
                .map(t -> t.customer_id)
                    .collect(Collectors.toSet());

        Set<Integer> recent_customers = valid.stream()
                .filter(t -> !t.date.isBefore(cutoff))
                        .map(t -> t.customer_id).collect(Collectors.toSet());

        List<Integer> inactive_customers = all_customers.stream()
                .filter(id -> !recent_customers.contains(id)).collect(Collectors.toList());

        System.out.println(inactive_customers);
        Map<YearMonth, Double> monthly_revenue = valid.stream()
                .collect(Collectors.groupingBy(
                        t -> YearMonth.from(t.date),
                        Collectors.summingDouble(t -> t.amount)));

        System.out.println( monthly_revenue);
        Map<Integer, Long> duplicate_ids = transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.id,
                        Collectors.counting()
                ))
                .entrySet().stream().filter(e -> e.getValue() > 1).collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> e.getValue()));

        System.out.println( duplicate_ids);

    }
}
