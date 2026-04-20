package MinMax;

import java.util.Arrays;
import java.util.List;

public class remDuplicate {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(10 , 20 , 10 , 50 ,60 ,20 );
        list.stream().distinct().forEach(System.out::println);
    }
}
