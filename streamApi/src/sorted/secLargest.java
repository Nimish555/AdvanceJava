package sorted;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class secLargest {
    static void main(String[] args) {
        List<Integer> lis = Arrays.asList(5,6,8,9,2,3);
        lis.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().ifPresent(System.out::println);

    }
}
