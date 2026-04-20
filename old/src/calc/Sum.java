package calc;
class measure{
    int num1, num2;
    measure(){   //user defined default constructor
      this(3 , 3);
    }
    measure(int num1 , int num2){  //parameterized constructor
        this.num1 = num1;
        this.num2 = num2;
    }
    void getSum(){
        System.out.println("sum = " + (num1 + num2));
    }
}
class multipy{
    int n1 , n2; // instance variable

    void getProd(int n1 , int n2){
        System.out.println("product =" + (n1*n2));
    }
    void getDivision(){
        System.out.println("divi = " + (n1/n2));
    }
}

public class Sum {
    static void main(String[] args) {
       measure m;   //object decleration
        m= new measure( );  //obj instantionation
       m.getSum();
       measure m2;
//        m2.getSum();

      multipy mm = new multipy( );
      mm.getProd(1 , 6);

        new measure(5 , 22).getSum(); //anonymous obj initialization
    }


    
}
