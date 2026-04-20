import java.util.Arrays;
import java.util.List;

public class redSingleString {
    static void main(String[] args) {
        List<String> list = Arrays.asList("java" , "Api" , "Block");
        String result = list.stream().reduce("" , (a , b)->a+b);
        System.out.println("result =" + result);




    }
}
