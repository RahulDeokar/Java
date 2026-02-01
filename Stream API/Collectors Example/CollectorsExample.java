import java.util.*;
import java.util.stream.Collectors;

class Student {
    String name;
    int marks;
    boolean passed;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.passed = marks >= 40;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public boolean isPassed() {
        return passed;
    }

    public String toString() {
        return name + "(" + marks + ")";
    }
}

public class CollectorsExample {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Rahul", 99),
                new Student("Amit", 40),
                new Student("Neha", 70),
                new Student("Rahul", 4341), // Duplicate name for toSet demo
                new Student("Sita", 35),
                new Student("Ram", 20)
        );

         System.out.println();

                      // 1. toList()

        List<String> namesList = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println("toList(): " + namesList);
        System.out.println();


                      // 2. toSet()

        Set<String> namesSet = students.stream()
                .map(Student::getName)
                .collect(Collectors.toSet());

        System.out.println("toSet(): " + namesSet);
        System.out.println();


                       // 3. toMap()

        Map<String, Integer> nameToMarks = students.stream()
                .collect(Collectors.toMap(
                        Student::getName,
                        Student::getMarks,
                        (oldVal, newVal) -> oldVal  // handle duplicate keys
                ));

        System.out.println("toMap(): " + nameToMarks);
        System.out.println();


                        // 4. joining()

        String joinedNames = students.stream()
                .map(Student::getName)
                .collect(Collectors.joining("- "));

        System.out.println("joining(): " + joinedNames);
        System.out.println();


                      // 5. groupingBy()

        Map<Boolean, List<Student>> groupedByPass = students.stream()
                .collect(Collectors.groupingBy(Student::isPassed));

        System.out.println("groupingBy(): " + groupedByPass);
        System.out.println();



     List<String> names = Arrays.asList("Ajay", "Amar", "John", "Jill", "Alice","Karnival","Suraj","Kajal","Rahul","Rakesh");

          Map<Character, List<String>> grouped = names.stream()
        .collect(Collectors.groupingBy(name -> name.charAt(0)));


        System.out.println(grouped);



                     // 6. partitioningBy()

        Map<Boolean, List<Student>> partitioned = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getMarks() >= 50));

        System.out.println("partitioningBy(): " + partitioned);
        System.out.println();


                    // 7. summarizingInt()

        IntSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingInt(Student::getMarks));


        System.out.println("summarizingInt():");
        System.out.println("  Count: " + stats.getCount());
        System.out.println("  Sum: " + stats.getSum());
        System.out.println("  Min: " + stats.getMin());
        System.out.println("  Max: " + stats.getMax());
        System.out.println("  Avg: " + stats.getAverage());
        System.out.println();


                   // 8. counting()

        long totalStudents = students.stream()
                .collect(Collectors.counting());
        System.out.println("counting(): " + totalStudents);
        System.out.println();
    }
}
