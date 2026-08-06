import java.util.Comparator;
import mypack.*;
public class Comparator2  implements Comparator 
 {
 public int compare(Object ob1,Object ob2)
 {
  Laptop l1=(Laptop)ob1;
  Laptop l2=(Laptop)ob2;
  if(l1.price>l2.price)
   return 1;
  else if(l1.price<l2.price)
   return -1;
  else
   return 0;
 }   
}
