package functinlaInterface;

@FunctionalInterface
interface Sub {
    int subtract(int n1, int n2);

}

public class MainFI {
    public static void main(String args[]) {
         Sub s = new Sub(){
             @Override
             public int subtract(int n1, int n2) {
                 return n1 - n2;

         }};
         int r = s.subtract(100 , 30);
        System.out.println("substraction = " + r );
        Sub s1 = (int n1 , int n2)-> n1 - n2;  //lamda expression
        int r1 = s1.subtract(100 , 30);
        System.out.println("substract = " + r1);
    }
}

//  functional Interface is a special type of interface which is declared by
//  FunctionalInterface Annotation and contains only 1 abstract methiod
