//Replace each null with the value "default" and capitalize all values.

import java.util.Arrays;
import java.util.List;

public class Example8 {
    
public static void main(String[]arg){

  List<String> inputList = Arrays.asList("Java", null, "Spring", null, "Kafka");


  List<String>ans =inputList.stream()
                            .map(s->s==null ?"default" :s)
                            .map(s->s.toUpperCase())
                            .toList();


  System.out.println("ANSWER IS : "+ans);

}
    
}
