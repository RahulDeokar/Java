//Get the average salary of all employees using Stream API.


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


public class Example7 {
    
 public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 50000),
            new Employee("Bob", 75000),
            new Employee("Charlie", 60000)
        );

        OptionalDouble average = employees.stream()

        .mapToDouble(Employee::getSalary)
        .average();

            System.out.println("Average is : "+average.getAsDouble());
        
    }
}
