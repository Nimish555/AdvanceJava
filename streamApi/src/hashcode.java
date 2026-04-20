import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class hashcode {
    static void main(String[] args) {
        List<String> Name = Arrays.asList("java" , "choco");
        ArrayList<String> arr= new ArrayList<>();
        arr.addAll(Name);
        System.out.println(arr);
        List<Integer> king = arr.stream().map(s -> s.hashCode()).toList();
        System.out.println(king);
    }
}
