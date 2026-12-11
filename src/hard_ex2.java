//2. E-commerce Transaction Analytics
//
//Given thousands of transactions containing:
//
//transactionId, customerId, productId, category, amount, transactionDate, status
//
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
}

public class Ecommerce {
    void main() {

        List<Transaction> transactions = Arrays.asList(
                new Transaction(1, 101, "P101", "Electronics", 50000, LocalDate.of(2026, 12, 6), "SUCCESS"),
                new Transaction(2, 102, "P102", "Clothing", 3000, LocalDate.of(2026, 12, 1), "SUCCESS"),
                new Transaction(3, 101, "P103", "Electronics", 25000, LocalDate.of(2026, 11, 26), "SUCCESS"),
                new Transaction(4, 103, "P104", "Furniture", 40000, LocalDate.of(2026, 11, 21), "SUCCESS"),
                new Transaction(5, 102, "P105", "Clothing", 5000, LocalDate.of(2026, 11, 11), "SUCCESS")
        );

        Predicate<Transaction> check = t -> t.status.equals("SUCCESS");

        List<Transaction> valid = transactions.stream()
                .filter(check)
                .collect(Collectors.toList());

        Map<Integer, Double> spending = new HashMap<>();

        for (Transaction t : valid) {
            spending.put(t.customer_id,
                    spending.getOrDefault(t.customer_id, 0.0) + t.amount);
        }

        System.out.println(spending);

        int highest_customer = -1;
        double highest_amount = 0;

        for (Map.Entry<Integer, Double> e : spending.entrySet()) {
            if (e.getValue() > highest_amount) {
                highest_amount = e.getValue();
                highest_customer = e.getKey();
            }
        }

        System.out.println(highest_customer);

        Map<String, Map<String, Double>> category_products = new HashMap<>();

        for (Transaction t : valid) {
            category_products.putIfAbsent(t.category, new HashMap<>());

            Map<String, Double> products = category_products.get(t.category);

            products.put(t.product,
                    products.getOrDefault(t.product, 0.0) + t.amount);
        }

        Map<String, String> top_product = new HashMap<>();

        for (String category : category_products.keySet()) {
            String product = "";
            double max = 0;

            for (Map.Entry<String, Double> e :
                    category_products.get(category).entrySet()) {
                if (e.getValue() > max) {
                    max = e.getValue();
                    product = e.getKey();
                }
            }

            top_product.put(category, product);
        }

        System.out.println(top_product);

        Map<Integer, Set<String>> customer_categories = new HashMap<>();

        for (Transaction t : valid) {
            customer_categories.putIfAbsent(t.customer_id, new HashSet<>());
            customer_categories.get(t.customer_id).add(t.category);
        }

        List<Integer> multi_category = new ArrayList<>();

        for (Integer id : customer_categories.keySet()) {
            if (customer_categories.get(id).size() >= 3) {
                multi_category.add(id);
            }
        }

        System.out.println(multi_category);

        Set<Integer> all_customers = transactions.stream()
                .map(t -> t.customer_id)
                .collect(Collectors.toSet());

        Set<Integer> recent_customers = valid.stream()
                .filter(t -> !t.date.isBefore(LocalDate.of(2026, 9, 12)))
                .map(t -> t.customer_id)
                .collect(Collectors.toSet());

        List<Integer> inactive_customers = new ArrayList<>();

        for (Integer id : all_customers) {
            if (!recent_customers.contains(id)) {
                inactive_customers.add(id);
            }
        }

        System.out.println(inactive_customers);

        Map<YearMonth, Double> monthly_revenue = new HashMap<>();

        for (Transaction t : valid) {
            YearMonth month = YearMonth.from(t.date);

            monthly_revenue.put(month,
                    monthly_revenue.getOrDefault(month, 0.0) + t.amount);
        }

        System.out.println(monthly_revenue);

        Map<Integer, Long> duplicates = transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.id,
                        Collectors.counting()
                ));

        Map<Integer, Long> duplicate_ids = new HashMap<>();

        duplicates.forEach((id, count) -> {
            if (count > 1) {
                duplicate_ids.put(id, count);
            }
        });

        System.out.println(duplicate_ids);
    }
}
