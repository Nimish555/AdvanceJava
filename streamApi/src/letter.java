import java.util.Arrays;
import java.util.List;

public class letter {
    static void main(String[] args) {
        List<String> ll = Arrays.asList("java" , "python" , "go");
        ll.stream().filter(n-> n.contains("o")).forEach(System.out::println);
    }
}
