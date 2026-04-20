import java.util.ArrayList;
import java.util.List;
class Emp{
    String name;
    Emp(String name){
        this.name = name;
    }
    String getName(){
        return name;
    }
        }
public class emplyee {
    static void main(String[] args) {
        ArrayList<Emp> arr = new ArrayList<>();
        arr.add(new Emp ("manu"));
        arr.add(new Emp("koko"));

        List<String> list = arr.stream().map(Emp::getName).toList();
        System.out.println(list);
    }
}
