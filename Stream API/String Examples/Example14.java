// Given a list, join elements using |, treating null as "N/A".


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example14 {
    
    public static void main(String[] args) {
        List<String> inputList = Arrays.asList("Ajay", "Bharat", "Rahul", "Loke", "JavaDeveloper", "Spring");

        String ans= inputList.stream()
        .filter(s->s!=null &&!s.trim().isEmpty())
        .map(s->(s==null ||s.isEmpty())?"N/A":s)
         .collect(Collectors.joining("|"));  

        System.out.println(ans);
    }
}
