import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Integer> list1 = List.of(2, 4, 50, 21, 22, 67);

        List<Integer> list2 = new ArrayList<>();
        list2.add(12);
        list2.add(22);
        list2.add(33);

        // FIX: mutable list (ArrayList)
        List<Integer> listEven = new ArrayList<>(Arrays.asList(23, 567, 12, 677));

        // Stream API (best way)
        List<Integer> evenFromList1 = list1.stream()
                .filter(i -> i % 2 == 0)
                .collect(Collectors.toList());

        // agar manually bhi add karna hai
        for (Integer i : list1) {
            if (i % 2 == 0) {
                listEven.add(i);
            }
        }

        System.out.println(list1);
        System.out.println(listEven);
        System.out.println(evenFromList1);
    }
}