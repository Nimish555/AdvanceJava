package area;
abstract class Arrea{
    abstract void getArea();
    void measure(){
        System.out.println("area of shape");
    }
}
class rect extends Arrea{
    void getArea(){
        System.out.println("area of abstract method");
    }
}

public class area2 {
    static void main(String[] args) {
       rect rr = new rect();
    }
}
