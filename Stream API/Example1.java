import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Example1 {

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {



        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);

        nums.stream()
                .filter(n -> n % 2 == 0)
                .forEach(n->System.out.println(n));

//================================================================================


   Predicate<Integer> checkNumber = n -> n % 2 == 0;

    List<Integer> nums2 = Arrays.asList(1, 2, 3, 4, 5);

        nums2.stream()
                .filter(checkNumber)
            .forEach(System.out::println);


//===============================================================================

        List<Integer> nums3 = Arrays.asList(101, 202, 303, 404, 505);

    nums3.stream()
            .filter(Example1::isEven)
            .forEach(n->System.out.print(n+" "));


}

}
