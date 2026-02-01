import java.util.*;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class SecondHighestSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 50000),
            new Employee("Bob", 75000),
            new Employee("Charlie", 60000)
        );

        double secondHighest = employees.stream()
            .map(Employee::getSalary)
            .sorted((a, b) -> Double.compare(b, a)) 
            .skip(1)
            .findFirst()
            .orElse(0.0);
            
        System.out.println("Second highest salary: " + secondHighest);
    }
}
