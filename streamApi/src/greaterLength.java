import java.util.Arrays;
import java.util.List;

public class greaterLength {
    static void main(String[] args) {
        List<String> mi = Arrays.asList("amana" , "keshav" , "arun");
        mi.stream().filter(s -> s.length() > 4).forEach(System.out::println);
    }
}
