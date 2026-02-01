import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example2{
    public static void main(String[] args) {
        
        List<String> inputList = Arrays.asList("Java", null, "Spring", null, "Kafka");

        List<String> filteredList = inputList.stream()
                .filter(s -> s != null)
                .collect(Collectors.toList());

        System.out.println(filteredList); 
    }
}
