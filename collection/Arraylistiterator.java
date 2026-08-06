import java.util.ArrayList;
import java.util.Iterator;
public class Arraylistiterator {
 public static void main(String args[])
 {
    ArrayList al=new ArrayList();
    al.add(10);
    al.add("sudar");
    al.add('c');
    al.add(1010);
    al.add('d');
    System.out.println("before sort"+al);
    Iterator i=al.iterator();
    while(i.hasNext())
    {
     if(i.next().equals(10))
     {
        i.remove();
     }

    }
    System.out.println("after sort"+al);
 }   
}
