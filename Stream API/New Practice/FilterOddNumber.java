import java.util.Arrays;

public class FilterOddNumber {

    public static void main(String[] args) {

        int[] arr = {3, 6, 9, 1, 2, 19};

        Arrays.stream(arr)
              .filter(n -> n % 2 != 0)
              .forEach(System.out::println);
    }
}
