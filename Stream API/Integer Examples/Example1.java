//Square each number in a list and collect only the distinct results.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example1 {


    public static void main(String[]args){

        List<Integer>number=Arrays.asList(2,8,1,2,5,12);
        
        List<Integer>ans=number.stream().
                                       map(s->s*s)
                                       .distinct()
                                       .collect(Collectors.toList());
        System.out.println(ans);

    }
}