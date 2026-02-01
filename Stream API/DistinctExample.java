import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctExample {

    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(1, 2, 2,11,77,11,55, 3, 3, 3, 4);

       List<Integer>result= nums.stream()
                .distinct()
               .sorted()
               .limit(5)
                .collect(Collectors.toList());


       for(int r:result){

           System.out.print(r+" ");
       }
    }
}
