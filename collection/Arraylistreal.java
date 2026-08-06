import java.util.ArrayList;
import java.util.Collections;
public class Arraylistreal {
 public static void main(String args[])
 {
    Laptop dell=new Laptop(50000,8,true);
    Laptop lenovo=new Laptop(60060,10,false);
    Laptop hp=new Laptop(100000,12,true);
    ArrayList al=new ArrayList();
    al.add(dell);
    al.add(lenovo);
    al.add(hp);
    Comparator2 c2=new Comparator2();
    Collections.sort(al,c2);
    System.out.println(al);
 }    
}
