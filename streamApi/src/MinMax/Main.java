package MinMax;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 6, 9, 77);
        Optional<Integer> res = list.stream().min((a,b) -> b - a);
        res.ifPresent(System.out::println);
    }
}
