import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Example2 {


    public static void main(String []args){

        List<Integer> num= Arrays.asList(1,4,3,9,1,22,2,55,33,21,22,55,99,13,44,77,89,2,6,7,7,8);


        List<Integer>Result=num.stream()
                                      .filter(n->n<50)
                .sorted()
                .distinct()
                .limit(7)
                .skip(2)
                .toList();


        for(int n:Result){
            System.out.print(n+" ");
        }
    }
}
