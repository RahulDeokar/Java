import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Optional;

public class reductionAggregationExample {
    public static void main(String[] args) {


        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);


        // reduce: sum
        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        sum.ifPresent(s -> System.out.println("Sum: " + s));
        
        
        // max
        Optional<Integer> max = numbers.stream().max(Integer::compare);
        max.ifPresent(m -> System.out.println("Max: " + m));


        // min
        Optional<Integer> min = numbers.stream().min((a,b)->a-b);
        min.ifPresent(m -> System.out.println("Min: " + m));


        // count
        long count = numbers.stream().count();
        System.out.println("Count: " + count);


        // sum with mapToInt
        int sumInt = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum (mapToInt): " + sumInt);

        // average
        double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("Average: " + average);

IntSummaryStatistics stats = numbers.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();  
                
                
                System.out.println(stats);
    }
}
