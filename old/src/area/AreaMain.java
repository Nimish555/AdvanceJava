package area;
abstract  class Area{
    Area(String msg){
        System.out.println( msg);
    }
    int r , l ,b;
    void getArea(){
        System.out.println("this is area class");
    }
}
class circle extends Area{
    circle(int r){
        super("good");
        super.r = r;
    }
    final double  Pi = 3.14;
    void getCircle(){
        double result = Pi * super.r * this.r;
        System.out.println("circle result " + result);
    }
}

public class AreaMain {
    static void main() {
//        circle c = new circle(12);
//        c.getCircle();

        Area a = new circle(5);  //upcasting -- child ko parent bnana
        a.getArea();

//        circle c =(circle) new  Area("king"); //downcasting -- parent ko child bnana
//        c.getCircle();
//        c.getArea();

        //abstract class is incomplete class (iska object nahi banta )
    }
}
