//Group strings by their length in a Map<Integer, List<String>>.

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example12 {
    public static void main(String[] args) {
        List<String> inputList = Arrays.asList("Ajay", "Bharat", "Rahul", "Loke", "JavaDeveloper", "Spring");

        Map<Integer, List<String>> groupedByLength = inputList.stream()
            .collect(Collectors.groupingBy(s->s.length()));

        System.out.println(groupedByLength);
    }
}
