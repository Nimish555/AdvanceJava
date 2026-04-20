import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Mapex {
    static void main(String[] args) {
        List<Integer> marks = Arrays.asList(10 , 12 , 15 ,55);
        ArrayList<Integer> list = new ArrayList<>();
        list.addAll(marks);
        System.out.println(list);
        List<Integer> grace5 = list.stream().filter(n-> n<40).map(n -> n + 5 ).toList();


        System.out.println(grace5);
    }
}
