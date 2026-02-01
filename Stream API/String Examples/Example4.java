//	Return true if all elements in the list are non-null and non-empty.

import java.util.Arrays;
import java.util.List;

public class Example4 {


public static void main(String[]args){


  List<String> inputList = Arrays.asList("Java", null, "Spring", null, "Kafka");


  Boolean ans=inputList.stream().allMatch(s->s.isEmpty());


  System.out.println("ANSWER IS : "+ans);
}
    
}
