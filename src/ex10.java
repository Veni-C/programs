//to implement parallel stream

import java.util.*;
import java.util.stream.*;
public class ex10 {
    void main(){
        List<Integer> nums = List.of(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
        System.out.println(nums.parallelStream().map(n -> n * 2).reduce(0, (a, b) -> a + b));
        nums.parallelStream().unordered().filter(n -> n > 50).forEachOrdered(n -> System.out.print(n + " "));
        System.out.println();
        List<String> lines = List.of("Java,Python", "C++,Go", "Rust,Java");
        System.out.println(lines.parallelStream().flatMap(s -> Arrays.stream(s.split(","))).distinct().toList());

        List<String> fruits = List.of("apple", "banana", "mango");
        System.out.println(fruits.parallelStream().collect(Collectors.toConcurrentMap(f -> f, f -> f.toUpperCase())));

        List<Integer> prices = List.of(150, 450, 1200, 80, 950, 2500);
        System.out.println(prices.parallelStream().collect(Collectors.groupingByConcurrent(p -> p < 500 ? "Budget" : "Premium")));
            }
        }


