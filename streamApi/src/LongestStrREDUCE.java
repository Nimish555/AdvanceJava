import java.util.Arrays;
import java.util.List;

public class LongestStrREDUCE {
    static void main(String[] args) {
        List<String> lst = Arrays.asList("Nimish" , "Shraddha " ,"nisha");
        String rws = lst.stream().reduce("" , (a,b)->a.length() > b.length()? a:b);
        System.out.println(rws);
    }
}
