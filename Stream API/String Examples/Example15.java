//Convert a list of strings to a Set, replacing nulls with "-".

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Example15 {
    
    public static void main(String[] args) {

        List<String> inputList = Arrays.asList("Ajay",null, "Bharat","", "Rahul", " ","Loke", "JavaDeveloper", "Spring");

        Set<String> ans= inputList.stream()
        .map(s->(s==null ||s.trim().isEmpty())?"-":s)
         .collect(Collectors.toSet());  

        System.out.println(ans);
    }
}
