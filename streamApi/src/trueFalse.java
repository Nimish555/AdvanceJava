import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class trueFalse {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3);
        ArrayList<Integer> val = new ArrayList<>();
        val.addAll(list);
        System.out.println(val);
        List<Boolean> bool = val.stream().map(n -> n%2 == 0).toList();
        System.out.println(bool);
    }
}
