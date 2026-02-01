//Count how many numbers are divisible by 3 in a list.


import java.util.Arrays;
import java.util.List;

public class Example3 {


    public static void main(String[]args){

        List<Integer>numbers=Arrays.asList(2,8,1,2,5,12);
        


        Long count=numbers.stream().filter(n->n/3==0).count();

        System.out.println("Number of element divisible by 3 is : " +count);
    }
}