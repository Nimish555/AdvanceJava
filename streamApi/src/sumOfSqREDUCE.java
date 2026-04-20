import java.util.Arrays;
import java.util.List;

public class sumOfSqREDUCE {
    static void main(String[] args) {
        List<Integer> lst = Arrays.asList(44 , 1 , 2);
        int rws = lst.stream().reduce(0 , (a,b)->a+b*b);
        System.out.println(rws);
    }
}
