package getset;

public class GetterDemo2 {
    public static void main(String args[])
    {
     GetterDemo gd=new GetterDemo();
     int num=gd.getPrice();
     System.out.println(num);   
     int num1=gd.setPrice(2500);
     System.out.println(num1);
    }
}
