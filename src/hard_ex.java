//1. Employee Intelligence System
//
//Given a list of employees containing:
//
//id, name, department, salary, age, joiningDate, skills
//
//Perform the following:
//- Group employees by department.
//- Find the second-highest salary in each department.
//- Find employees earning above their department's average salary.
//- Find the top 3 employees in each department.
//- Find the most common skill across all employees.
//- Convert the result into Map<String, List<String>>, where department maps to employee names.
import java.util.*;
import java.time.*;
import java.util.stream.*;
class Employee {
    int id;
    String name;
    String department;
    double salary;
    int age;
    LocalDate joiningDate;
    List<String> skills;

    Employee(int id, String name, String department,
             double salary, int age,
             LocalDate joiningDate, List<String> skills) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.joiningDate = joiningDate;
        this.skills = skills;
    }
}
public class hard_ex {
void main()
{
    List<Employee> employees = Arrays.asList(
            new Employee(1, "Arun", "IT", 80000, 25,
                    LocalDate.of(2022, 5, 10),
                    Arrays.asList("Java", "SQL", "Spring")), new Employee(2, "Bala", "IT", 90000, 28,
                    LocalDate.of(2021, 3, 15),
                    Arrays.asList("Java", "Python", "SQL")), new Employee(3, "Charan", "IT", 70000, 24,
                    LocalDate.of(2023, 1, 20),
                    Arrays.asList("Java", "React")), new Employee(4, "David", "HR", 50000, 30,
                    LocalDate.of(2020, 7, 12),
                    Arrays.asList("Communication", "Excel")), new Employee(5, "Elan", "HR", 60000, 27,
                    LocalDate.of(2022, 8, 18),
                    Arrays.asList("Excel", "Management")), new Employee(6, "Farhan", "HR", 55000, 26,
                    LocalDate.of(2021, 11, 5),
                    Arrays.asList("Communication", "Java")), new Employee(7, "Gokul", "Finance", 75000, 29,
                    LocalDate.of(2019, 4, 25),
                    Arrays.asList("Excel", "SQL")), new Employee(8, "Hari", "Finance", 85000, 31,
                    LocalDate.of(2018, 9, 14),
                    Arrays.asList("SQL", "Python")), new Employee(9, "Ishan", "Finance", 65000, 23,
                    LocalDate.of(2023, 6, 1),
                    Arrays.asList("Java", "Excel"))
    );
Map<String,List<String>> dept_group=employees.stream().collect(Collectors.groupingBy(d->d.department,Collectors.mapping(n -> n.name, Collectors.toList())));
System.out.println(dept_group);
Map<String, Optional<Double>> res = employees.stream().collect(Collectors.groupingBy(e -> e.department, Collectors.mapping(e -> e.salary, Collectors.collectingAndThen(
                                            Collectors.toList(),
                                            s -> s.stream()
                                                    .distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst()))));
System.out.println(res);
    Map<String, Double> avg_salary = employees.stream()
            .collect(Collectors.groupingBy(
                    e -> e.department,
                    Collectors.averagingDouble(e -> e.salary)
            ));

    Map<String, List<Employee>> above_avg = employees.stream()
            .filter(e -> e.salary > avg_salary.get(e.department))
            .collect(Collectors.groupingBy(e -> e.department));
System.out.println(above_avg);
    Map<String, List<Employee>> top3 = employees.stream()
            .collect(Collectors.groupingBy(
                    e -> e.department,
                    Collectors.collectingAndThen(
                            Collectors.toList(),
                            list -> list.stream()
                                    .sorted(Comparator.comparingDouble(
                                            (Employee e) -> e.salary
                                    ).reversed())
                                    .limit(3)
                                    .collect(Collectors.toList())
                    )
            ));

System.out.println(top3);
    Map.Entry<String, Long> common_skill = employees.stream()
            .flatMap(e -> e.skills.stream())
            .collect(Collectors.groupingBy(
                    s -> s,
                    Collectors.counting()
            ))
            .entrySet()
            .stream()
            .max(Map.Entry.comparingByValue())
            .orElse(null);
System.out.println(common_skill);

    Map<String, List<String>> dept_names = employees.stream()
            .collect(Collectors.groupingBy(
                    e -> e.department,
                    Collectors.mapping(
                            e -> e.name,
                            Collectors.toList()
                    )
            ));
System.out.println(dept_names);

}
}
