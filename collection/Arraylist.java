import java.util.ArrayList;

public class Arraylist {
    public static void main(String args[])
    {
        ArrayList al=new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add("sudar");
        al.add(null);
         System.out.println(al.size());
        System.out.println(al.isEmpty());
        System.out.print(al.contains(10));
        System.out.println(al.containsAll(al));//collection parameter
        System.out.println(al);
         al.remove(null);
       System.out.println(al);
       al.removeAll(al);
       System.out.println(al);
       System.out.println(al.isEmpty());
       System.out.println(al.size());
       ArrayList a2=new ArrayList();
       a2.add("s");
       a2.add("mani");
       System.out.println(a2);
       a2.retainAll(a2);
       System.out.print(a2);
      System.out.println(a2.get(1));
      System.out.println(a2.indexOf("s"));
      System.out.println(a2.lastIndexOf("mani"));
    }
}
