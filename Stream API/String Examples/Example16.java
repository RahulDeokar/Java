//Create a Map where keys are strings and values are their 
// lengths (excluding nulls).


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example16 {
    public static void main(String[] args) {

        List<String> inputList = Arrays.asList("Ajay", null, "Bharat", "", "Rahul", " ", "Loke", "JavaDeveloper", "Spring");

        Map<String, Integer> ans = inputList.stream()
                .filter(s -> s != null && !s.trim().isEmpty()) 
                .collect(Collectors.toMap(
                        s -> s,
                        s -> s.length()
                ));

        System.out.println(ans);
    }
}
