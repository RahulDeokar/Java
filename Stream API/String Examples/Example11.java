import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example11 {

    public static void main(String[] args) {

        List<String> inputList = Arrays.asList("Ajay", "Bharat",null, " ", "JavaDeveloper", null, "Spring", null, "Amar", "Kafka");

        List<String> ans = inputList.stream()
            .filter(s -> s != null && !s.trim().isEmpty()) 
            .sorted((s1, s2) -> Integer.compare(s1.length(), s2.length())) 
            .collect(Collectors.toList()); 

        System.out.println("ANSWER IS : " + ans);
    }
}
