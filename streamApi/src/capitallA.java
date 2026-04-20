import java.util.*;
import java.util.Arrays;
import java.util.List;

public class capitallA {
    static void main(String[] args) {
        List<String> str = Arrays.asList("Aplle" , "Doggy" , "missionary" , "All" , "Angella ");
        str.stream().filter(n -> n.startsWith("A")).forEach(System.out::println);
    }
}
