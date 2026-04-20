
import java.util.*;
import java.util.List;
import java.util.ArrayList;

public class even {
    static void main() {

        List<Integer> list =  Arrays.asList(20 , 55 , 50 , 58 ,99);
        list.stream().filter(n-> n%2 == 0).forEach(System.out::println);
    }
}
