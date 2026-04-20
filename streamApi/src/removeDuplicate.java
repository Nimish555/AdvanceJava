import java.util.Arrays;
import java.util.List;

public class removeDuplicate {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,5,6,8,77,5,5,6);
         list.stream().distinct().forEach(System.out::println);

    }
}
