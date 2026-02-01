import java.util.Arrays;
import java.util.List;


class Student {

   String name;
   int marks;

   Student(String name, int marks) {
       this.name = name;
       this.marks = marks;
   }

   public String getName() {
       return name;
   }

   public int getMarks() {
       return marks;
   }
}

public class Example4 {

   public static void main(String[] args) {

       Student st1 = new Student("Rahul", 99);
       Student st2 = new Student("Shubham", 33);
       Student st3 = new Student("Sandip", 77);
       Student st4 = new Student("Gunwant", 66);

       List<Student> students = Arrays.asList(st1, st2, st3, st4);


List<Student> sortedStudent = students.stream()

        .sorted((s1, s2) -> Integer.compare(s1.getMarks(), s2.getMarks()))
        .toList();


   }
}
