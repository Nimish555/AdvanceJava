import java.util.*;
public class unique {
    static void main(String[] args) {
        List<Integer> mm = Arrays.asList(10 , 20 , 20 , 30);
        mm.stream().distinct().filter(n -> n>15).forEach(System.out::println);
    }
}
