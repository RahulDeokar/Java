//Sort a list of integers in descending order using streams.



import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Example4 {


    public static void main(String[]args){

        List<Integer>numbers=Arrays.asList(2,8,1,2,5,12);
        

        List<Integer>ans=numbers.stream().sorted((a,b)->b-a).collect(Collectors.toList());


        System.out.println(ans);
    }
}