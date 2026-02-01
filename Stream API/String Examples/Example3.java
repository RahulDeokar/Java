//Count how many null or empty strings are present in a list.

import java.util.Arrays;
import java.util.List;

public class Example3 {
    
 public static void main(String[] args) {
        
        List<String> inputList = Arrays.asList("Java", null, "Spring", null, "","Kafka");

       Long emptyCount = inputList.stream()
                .filter(s -> s == null || s.isEmpty())
                .count();
             

        System.out.println(emptyCount); 
    }
}
