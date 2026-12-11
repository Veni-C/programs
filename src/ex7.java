//to implement optional class
import java.util.*;
import java.util.stream.*;

class emp {
    String name;
    int salary;

    emp(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class ex7 {
    void main() {
        List<emp> employees = List.of(
                new emp("aruna", 30000),
                new emp("anu", 60000),
                new emp("priya", 45000),
                new emp("raji", 70000)
        );

        Optional<emp> res = employees.stream().filter(e -> e.salary < 10000).findFirst();

        System.out.println(res.isPresent());
        System.out.println(res.isEmpty());
        System.out.println(res.map(e -> e.name).orElse("not found name"));
        System.out.println(res.map(e -> e.name).orElseGet(() -> "default user"));

        res.ifPresent(e -> System.out.println(e.name));
        res.ifPresentOrElse(e -> System.out.println(e.name), () -> System.out.println("No match"));

        Optional<emp> high = employees.stream().filter(e -> e.salary > 50000).findFirst();
        System.out.println(high.filter(e -> e.name.startsWith("a")).map(e -> e.name).orElseThrow());
    }
}
