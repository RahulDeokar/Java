import java.util.Arrays;
import java.util.List;

public class MapExample {
    public static void main(String[] args) {
        
        List<String> names = Arrays.asList("rahul", "amit", "neha");

        names.stream()
              .map(name -> name.toUpperCase())
                .forEach(n -> System.out.println(n));
    }
}