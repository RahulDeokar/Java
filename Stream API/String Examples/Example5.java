//Given a list of strings, return only those that are not null
// and contain more than 5 characters.


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example5 {

public static void main(String[]args){


  List<String> inputList = Arrays.asList("Java", null, "Spring", null, "Kafka");


  List<String>ans =inputList.stream().filter(s->s!=null &&s.length()>5).collect(Collectors.toList());

                      


  System.out.println("ANSWER IS : "+ans);
}
    
}
//.filter(s -> s != null && s.length() > 5).toList();