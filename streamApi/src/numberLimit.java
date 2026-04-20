import java.util.Arrays;
import java.util.List;

public class numberLimit {
    public static void main(String[] args) {
        List<Integer> ll = Arrays.asList(10 , 50 ,66 ,8 ,9 ,6);
        ll.stream().filter(n-> (n>=50 && n<=60)).forEach(System.out::println);
    }
}
