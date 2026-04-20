package lambda;
interface PString{
    boolean checkPalin(String info);
}

public class string {
    static void main(String[] args) {

//        var list = new ArrayList<String>();
//        var map = new HashMap<Integer , String>();
//        var number = 20;

        

        PString ps = (String info)->{
            return new StringBuilder(info).reverse().toString().equals(info);
        };
        if(ps.checkPalin("AcA"))
        {
            System.out.println("palindrome");

        }else{
            System.out.println("not");
        }
    }
}
