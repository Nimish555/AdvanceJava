package methodRef;
class Circle{
    double area(int r){
        return Math.PI * r*r;
    }
}
@FunctionalInterface
interface Area{
    double getArea(int num);
}
public class Method {
    static void main(String[] args) {
        Circle c = new Circle();
        Area ca = c::area;  //method refrencing
        System.out.println("Area =" + ca.getArea(34));
    }
}
