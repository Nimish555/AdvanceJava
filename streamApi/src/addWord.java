import java.util.*;
import java.util.Arrays;

public class addWord {
    static void main(String[] args) {
      List<String> ll = Arrays.asList("k" , "lol" , "plo");
      ll.stream().map(s->"index" + s).forEach(System.out::println);
    }
}
