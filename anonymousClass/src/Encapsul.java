import java.util.ArrayList;

class product {
    private int pid;
    private String productName;
    private int quantity;
    private double price;

    public product(int pid, String productName, double price, int quantity) {
        super();
        this.pid = pid;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPid() {
      return pid;
    }

    public String  getProductName(){
        return productName;
    }
}
public  class Encapsul {
    public static void main(String[] args) {
        ArrayList<product> list = new ArrayList<product>();
        list.add(new product(1 ,  "mobile" , 2000 , 10));
        list.add(new product(2 ,  "Mobile" , 4000 , 30));
        list.add(new product(3 ,  "Laptop" ,2000 , 40 ));
        list.add(new product(4 ,  "liza" ,369  ,50 ));
        System.out.println("product ID\tProduct Name \t Price \t quantity");
        for(product p : list){
            String result = String.format("\t%d\t%s\t%f\t%d" ,
                    p.getPid() , p.getProductName() , p.getPrice() , p.getQuantity());
            System.out.println(result);
        }
    }
}
