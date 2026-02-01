//Filter out strings that start with the letter "A" (case-insensitive).


import java.util.Arrays;
import java.util.List;

public class Example9 {

public static void main(String[]arg){

  List<String> inputList = Arrays.asList("Ajay",null," ","Java","Spring", "Amar", "Kafka");


  List<String>ans =inputList.stream()
                            
                            .filter(s->s!=null && s.startsWith("A"))
                            .toList();


  System.out.println("ANSWER IS : "+ans);

}
    
}
