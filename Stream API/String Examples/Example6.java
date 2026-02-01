//Convert each string in a list to uppercase, skipping null values.

import java.util.Arrays;
import java.util.List;

public class Example6 {
    
public static void main(String[]args){


  List<String> inputList = Arrays.asList("Java", null, "Spring", null, "Kafka");


  List<String>ans =inputList.stream()
                           // .map(String::toUpperCase)
                            .map(s->s.toUpperCase())
                            .toList();


  System.out.println("ANSWER IS : "+ans);
}
    
}
