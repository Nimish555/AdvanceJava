import java.util.Arrays;
import java.util.List;

public class streamRed {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(12,14,15,456);
        int result = list.stream().reduce(1 , (a,b)-> a > b ? a :b );
        System.out.println(result);
    }
}
