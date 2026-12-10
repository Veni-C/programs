//program for collection api

//1. Create an emp1 class with name, dept, and salary fields, and initialize a List of employees.
//2. Filter employees with a salary greater than 40,000, extract their salaries, and collect them into a List.
//3. Extract all employee names and collect them into a Set using Collectors.toSet().
//4. Convert the employee list into a Map with name as the key and dept as the value using Collectors.toMap().
//5. Group employees by their department (dept) using Collectors.groupingBy().
//6. Partition employee names into two groups based on whether their salary is greater than 40,000 using Collectors.partitioningBy() and Collectors.mapping().
//7. Join all employee names into a single comma-separated String using Collectors.joining().
//8. Filter employees in the "IT" department and count them using Collectors.counting().
//9. Find the employee with the highest salary using Collectors.maxBy().
//10. Calculate the average salary of all employees using Collectors.averagingInt().
//11. Print all the collected results
import java.util.stream.*;
import java.util.*;
import java.util.stream.Collectors.*;
class emp1
{
    String name;
    String dept;
    int salary;

    emp1(String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }
}
public class ex8 {
void main()
{
    List<emp1> employees = List.of(new emp1("anu", "IT", 40000),
            new emp1("raji", "HR", 30000),
            new emp1("priya", "IT", 60000),
            new emp1("aruna", "HR", 45000)
    );
List<Integer> l=employees.stream().filter(e->e.salary>40000).map(e -> e.salary).toList();
Set<String> s=employees.stream().map(e -> e.name).collect(Collectors.toSet());
Map<String,String> m=employees.stream().collect(Collectors.toMap(e->e.name,e->e.dept));
Map<String, List<emp1>> group = employees.stream().collect(Collectors.groupingBy(e -> e.dept, Collectors.toList()));

Map<Boolean, List<String>> partition = employees.stream().collect(Collectors.partitioningBy(e -> e.salary > 40000, Collectors.mapping(e -> e.name, Collectors.toList())));
String names = employees.stream().map(e -> e.name).collect(Collectors.joining(", "));
long count = employees.stream().filter(e -> e.dept.equals("IT")).collect(Collectors.counting());
Optional<emp1> max = employees.stream().collect(Collectors.maxBy(Comparator.comparingInt(e -> e.salary)));
double  avg = employees.stream().collect(Collectors.averagingInt(e -> e.salary));
    System.out.println("list: " + l);
    System.out.println("set: " + s);
    System.out.println("map: " + m);
    System.out.println("grouping: " + group);
    System.out.println("partitioning: " + partition);
    System.out.println("names: " + names);
    System.out.println("count: " + count);

    max.ifPresent(e ->
            System.out.println("highest Salary: " + e.name + " " + e.salary)
    );

    System.out.println("average Salary: " + avg);
}
}
