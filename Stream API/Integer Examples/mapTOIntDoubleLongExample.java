import java.util.Arrays;
import java.util.List;

public class mapTOIntDoubleLongExample {

    public static void main(String[] args) {

        List<String> numbers = Arrays.asList("10", "20", "30", "40");

        // 1️⃣ mapToInt

        int sumInt = numbers.stream()
                .mapToInt(Integer::parseInt) // convert String -> int
                .sum();
        System.out.println("Sum (Int): " + sumInt);


        // 2️⃣ mapToDouble

        double averageDouble = numbers.stream()
                .mapToDouble(Double::parseDouble) // convert String -> double
                .average()
                .orElse(0.0);
        System.out.println("Average (Double): " + averageDouble);


        // 3️⃣ mapToLong

        long maxLong = numbers.stream()
                .mapToLong(Long::parseLong) // convert String -> long
                .max()
                .orElse(0);
                
        System.out.println("Max (Long): " + maxLong);
    
    }
}
