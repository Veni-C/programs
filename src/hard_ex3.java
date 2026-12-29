// Requirements:
// 1. Remove duplicate transactions, keep only "SUCCESS" with amount > 100, and extract sorted IDs.
// 2. Flatten nested department employee skills into a sorted list of unique uppercase skills.
// 3. Group products by category and map each category to product names costing more than 200.
// 4. Merge inventory maps from two warehouses by summing quantities of matching fruits.
// 5. Partition daily temperatures into >= 25 (true) and < 25 (false), calculating the average for each group.

import java.util.*;
import java.util.stream.*;

class Product {
    String name, category;
    double price;

    Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }}
public class hard_ex3{
    void main()
    {
        List<String> transactions = Arrays.asList(
                "T1:250:SUCCESS",
                "T2:100:FAILED",
                "T3:500:SUCCESS",
                "T1:250:SUCCESS",
                "T4:50:SUCCESS"
        );

        List<String> valid_tx_ids = transactions.stream()
                .distinct()
                .map(tx -> tx.split(":"))
                .filter(parts -> "SUCCESS".equals(parts[2]))
                .filter(parts -> Integer.parseInt(parts[1]) > 100)
                .map(parts -> parts[0])
                .sorted()
                .collect(Collectors.toList());

        System.out.println("1. Valid Transaction IDs: " + valid_tx_ids);


        // --- 2. Flattening Nested Data (flatMap) ---
        Map<String, List<List<String>>> dept_skills = Map.of(
                "Engineering", Arrays.asList(Arrays.asList("Java", "SQL"), Arrays.asList("Java", "Docker")),
                "Data", Arrays.asList(Arrays.asList("Python", "SQL"), Arrays.asList("Spark"))
        );

        List<String> unique_skills = dept_skills.values().stream()
                .flatMap(List::stream)
                .flatMap(List::stream)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("2. Unique Company Skills: " + unique_skills);


        // --- 3. Grouping and Downstream Aggregation ---
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Mouse", "Electronics", 25.0),
                new Product("Desk", "Furniture", 300.0),
                new Product("Chair", "Furniture", 150.0),
                new Product("Monitor", "Electronics", 300.0)
        );

        Map<String, List<String>> expensive_by_category = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.filtering(
                                p -> p.price > 200,
                                Collectors.mapping(
                                        p -> p.name,
                                        Collectors.toList()
                                )
                        )
                ));

        System.out.println("3. Products > 200 by Category: " + expensive_by_category);


        // --- 4. Merging and Summing Maps ---
        Map<String, Integer> warehouse_a = Map.of("Apples", 50, "Bananas", 30, "Oranges", 20);
        Map<String, Integer> warehouse_b = Map.of("Bananas", 40, "Oranges", 10, "Grapes", 60);

        Map<String, Integer> total_inventory = Stream.concat(
                        warehouse_a.entrySet().stream(),
                        warehouse_b.entrySet().stream()
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        Integer::sum
                ));

        System.out.println("4. Merged Inventory: " + total_inventory);


        // --- 5. Partitioning and Custom Reduction ---
        List<Integer> temps = Arrays.asList(18, 22, 31, 15, 29, 35, 12);

        Map<Boolean, Double> avg_temps = temps.stream()
                .collect(Collectors.partitioningBy(
                        temp -> temp >= 25,
                        Collectors.averagingInt(Integer::intValue)
                ));

        System.out.println("5. Partitioned Avg Temps: " + avg_temps);
    }
}