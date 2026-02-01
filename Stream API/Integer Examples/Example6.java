//Get the name of the highest-paid employee using Stream API.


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

public class Example6 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 50000),
            new Employee("Bob", 75000),
            new Employee("Charlie", 60000)
        );

        Optional<String> highestPaidEmployeeName = employees.stream()

        .max((a, b) -> Double.compare(a.getSalary(), b.getSalary())).map(Employee::getName);

           

        highestPaidEmployeeName.ifPresent(name -> 
            System.out.println("Highest paid employee: " + name)
        );
    }
}
