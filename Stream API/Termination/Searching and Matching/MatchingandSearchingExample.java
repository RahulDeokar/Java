import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class MatchingandSearchingExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5,5,5,5);


             // 1. findFirst() → first element

        Optional<Integer> first = numbers.stream().findFirst();

        System.out.println("\nfindFirst: " + first.get());



             // 2. findAny() → any element

        Optional<Integer> any = numbers.stream().findAny();
        System.out.println("6 : findAny: " + any.get());



            // 3. anyMatch() → is there any value > 100?

        boolean anyMatch = numbers.stream().anyMatch(n -> n > 100);
        System.out.println("\nanyMatch > 100: " + anyMatch);  // false



           // 4. allMatch() → are all numbers > 0?

        boolean allMatch = numbers.stream().allMatch(n -> n > 0);
        System.out.println("allMatch > 0: " + allMatch);  // true



             // 5. noneMatch() → are none less than 0?
        
        boolean noneMatch = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("noneMatch < 0: " + noneMatch);  // true

           
 
        }
    }

