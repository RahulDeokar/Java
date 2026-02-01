//Join a list of strings into a single comma-separated string, 
// skipping null and empty.


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example13 {
    

    public static void main(String[] args) {
        
        List<String> inputList = Arrays.asList("Ajay", "Bharat", "Rahul", "Loke", "JavaDeveloper", "Spring");

        String ans= inputList.stream()
        .filter(s->s!=null &&!s.trim().isEmpty())
         .collect(Collectors.joining("-"));  

        System.out.println(ans);
    }
}
