import java.util.LinkedHashSet;
public class Linkedhashsetdemo {
  public static void main(String args[])   
  {
    LinkedHashSet lhs=new LinkedHashSet();
    lhs.add(10);
    lhs.add(20);
    lhs.add(67);
    lhs.add(50);
    lhs.add(60);
    lhs.add("kumar");
    lhs.add("mani");
    System.out.println(lhs);
   lhs.add(10);
   lhs.add(50);
   lhs.add(60);
  System.out.println(lhs);
  }
}
