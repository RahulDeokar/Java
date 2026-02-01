//Convert each string to its length (nulls count as 0).


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example7 {

    public static void main(String[]arg){

  List<String> inputList = Arrays.asList("Java", null, "Spring", null, "Kafka");


  List<Integer>ans =inputList.stream().map(s->s!=null?s.length():0).collect(Collectors.toList());
                           


  System.out.println("ANSWER IS : "+ans);

}
    
}

