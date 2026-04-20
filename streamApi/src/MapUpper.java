import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MapUpper {
    static void main(String[] args) {
         List<String> arr = Arrays.asList("sachin" , "koko" , "jojo");
         ArrayList<String> list = new ArrayList<>();
         list.addAll(arr);
        System.out.println(list);
        List<String> up = list.stream().map(m->m.toUpperCase()).toList();
        System.out.println(up);

    }
}
