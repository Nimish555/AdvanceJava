import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class cls {
    static void main(String[] args) {

        List data = Arrays.asList(25 , 22 , 25 ,65); 
//        List data = List.of(56 , 89);
//        Stream info = Stream.of(55, 66 , 88);


        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(99);
        list.addAll(data);
        System.out.println(list);
        Stream listStream = list.stream();    //stream ka object
//        listStream.filter(null).toList();
//        listStream.filter(null).toList();   // dubara perform nahi kr sakte bec data flow ho chuka hai too naya object banega fir

//        list.stream().filter(n -> n % 2 == 0 ).forEach(System.out::println);
//        List<Integer> g50 = list.stream().filter(n -> n>50).collect(Collectors.toList);
        list.stream().filter((n)-> {return n>70;}).forEach((value)->System.out.print(value + " "));
        System.out.println();
        list.stream().filter(n-> n>50 && n<70).forEach((value)->System.out.print(value + " "));

    }
}
