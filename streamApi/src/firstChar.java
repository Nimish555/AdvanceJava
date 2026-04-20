import java.util.Arrays;
import java.util.List;

public class firstChar {
    static void main(String[] args) {
        List<String> list = Arrays.asList("java" , "py" , "lokokok");
        list.stream().map(s->s.charAt(0)).forEach(System.out::println);
    }
}
