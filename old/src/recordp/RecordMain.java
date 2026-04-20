package recordp;
//class{
//    int sid;
//    int rolno;
//    String name;
//        }
record Student (int sid , String name , int rollno){};
public class RecordMain {
    static void main(String[] args) {
        Student s = new Student(1 , "nimish" , 1);
        System.out.println(s.sid());
        System.out.println(s.name());
        System.out.println(s.rollno());

    }
}
