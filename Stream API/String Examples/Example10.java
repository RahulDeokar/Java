//Sort a list of strings alphabetically, treating null as last.


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Example10 {

public static void main(String[]arg){

  List<String> inputList = Arrays.asList("Ajay",null," ","Java","Spring", "Amar", "Kafka");


List<String> ans = inputList.stream()
    .filter(s -> s != null)
    .sorted(Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER))
    .toList();

  System.out.println("ANSWER IS : "+ans);

}
    
}
