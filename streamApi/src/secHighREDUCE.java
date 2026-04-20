import java.util.Arrays;
import java.util.List;

public class secHighREDUCE {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(5 , 6 , 9 ,7);
        int max = list.stream().reduce(1,(a,b)->a>b?a:b);
//        int res = list.stream().reduce(1,(a,b)->)
    }
}
