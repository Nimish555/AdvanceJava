import java.util.Arrays;
import java.util.List;

public class reduceEvenSum {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(44 , 55 ,66 ,88 ,99);
        int result = list.stream().filter(n -> n%2 == 0).reduce(0 , (a,b)-> a + b);
        System.out.println("sum of even = " + result);
    }
}
