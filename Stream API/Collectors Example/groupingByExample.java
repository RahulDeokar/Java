// Count number of employees in each department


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


    public  String toString(){
        return name;
    }

 
}

public class groupingByExample {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "HR"),
            new Employee("Bob", "HR"),
            new Employee("Charlie", "IT"),
            new Employee("David", "IT"),
            new Employee("Eva", "Finance")
        );

        Map<String,Long> countByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                 Collectors.counting()
            ));

        System.out.println(countByDept);

            Map<String, List<Employee>> countByDept2 = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));


        System.out.println(countByDept2);
    }
}
