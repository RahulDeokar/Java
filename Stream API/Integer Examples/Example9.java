//List all employee names in uppercase who belong to the "HR" department.


import java.util.*;
import java.util.stream.*;

class Employee {
    private String name;
    private String department;

    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }
}

public class Example9 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "Hr"),
            new Employee("Bob", "Hr"),
            new Employee("Charlie", "IT"),
            new Employee("David", "IT"),
            new Employee("Eva", "Finance")
        );

    List<String> HRPersons= employees.stream()
        .filter(e -> "HR".equalsIgnoreCase(e.getDepartment()))
        .map(s->s.getName().toUpperCase())
        .collect(Collectors.toList());


        System.out.println(HRPersons);
    }
}
