import java.util.Arrays;
import java.util.List;

public class intToString {
    static void main(String[] args) {
        List<Integer> ll = Arrays.asList(10 , 20 , 30);
        ll.stream().map(s->s.toString()).forEach(System.out::println);
    }
}
