import java.util.*;
import java.util.stream.*;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', salary=" + salary + "}";
    }

}

public class PartionByExample {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 45000),
            new Employee("Bob", 55000),
            new Employee("Charlie", 60000),
            new Employee("David", 50000),
            new Employee("Eva", 52000)
        );

        Map<Boolean, List<Employee>> partitioned = employees.stream()
            .collect(Collectors.partitioningBy(emp -> emp.getSalary() > 50000));

        System.out.println("Employees with salary > 50K:");

        partitioned.get(true).forEach(System.out::println);

        System.out.println("\nEmployees with salary <= 50K:");
        
        partitioned.get(false).forEach(System.out::println);
    }
}
