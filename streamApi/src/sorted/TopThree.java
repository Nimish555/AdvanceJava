package sorted;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TopThree {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(5,4,6,8,9);
//        list.stream().sorted().skip(list.size()-3).forEach(System.out::println);
        list.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
    }
}
