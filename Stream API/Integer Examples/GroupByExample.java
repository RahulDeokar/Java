
import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;

 
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

  
    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return name;
    }
}




public class GroupByExample {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "HR"),
            new Employee("Bob", "HR"),
            new Employee("Charlie", "IT"),
            new Employee("David", "IT"),
            new Employee("Eva", "Finance")
        );

        Map<String, List<Employee>> groupedByDept = employees.stream()
            .collect(Collectors.groupingBy(emp->emp.getDepartment()));

        System.out.println(groupedByDept);
    }
}


