//Find the maximum and minimum number from a list using Stream API


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Example2 {


    public static void main(String[]args){

        List<Integer>numbers=Arrays.asList(2,8,1,2,5,12);
        
                 

        Optional<Integer> min = numbers.stream().min((a, b) -> a - b);
        System.out.println("min: " + min.get());



        Optional<Integer> max = numbers.stream().max((a, b) -> a - b);
        System.out.println("max: " + max.get());

        System.out.println("MIN : "+min+" "+"MAX : "+max);
    }
}