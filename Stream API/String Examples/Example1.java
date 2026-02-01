import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example1 {
    public static void main(String[] args) {

        List<String> inputList = Arrays.asList("Apple", null, "", "Banana", " ", null, "Cherry");

        List<String> ans = inputList.stream()
                .map(s->(s==null || s.isEmpty())?"-":s)
                .collect(Collectors.toList());

        System.out.println(ans);
    }
}
