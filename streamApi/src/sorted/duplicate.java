package sorted;
import java.util.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class duplicate {
    static void main(String[] args) {
        List<Integer> str = Arrays.asList(1 , 2 , 3 ,2 ,8 ,9 ,1);
        Set<Integer> res = new HashSet<Integer>();
        List<Integer> dupl = str.stream()
                .filter(x -> !res.add(x))
                .collect(Collectors.toList());
        System.out.println(dupl);

    }

}
