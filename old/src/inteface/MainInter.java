package inteface;
interface Message{
    void displayMsg();
    default void displayMsg(String Msg){
        System.out.println("hello");
    }
    static  void displayInfo(){
        System.out.println("static method");
    }
}
class DisplayMessage implements Message{
    @Override
    public void displayMsg(){
        System.out.println("main method call");
    }
    public void displayMsg(String Msg){
        System.out.println("defult");
    }

}
public class MainInter {
    static void main(String[] args) {
       DisplayMessage ms = new DisplayMessage();
       ms.displayMsg();
       ms.displayMsg("this is second method");
       Message.displayInfo();
    }
}
