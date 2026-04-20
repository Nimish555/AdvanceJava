import java.util.Arrays;
import java.util.List;

public class UpperConcat {
    static void main(String[] args) {
        List<String> list = Arrays.asList("jump" , "liko" , "op");
        String ans = list.stream().map(String::toUpperCase).reduce("" , (a,b)->a+b);
        System.out.println(ans);
    }
}
