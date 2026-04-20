abstract class Animal{
    abstract void sound();
}
public class abstraxt {
    public static void main(String[] args) {
         Animal a = new Animal(){
             void sound(){
                 System.out.println("roar");
             }
         };
         a.sound();
    }
}