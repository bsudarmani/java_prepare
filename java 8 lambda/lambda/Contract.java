public interface Contract
{
 public static void sam()
{
 System.out.println("sample");
}
 public default void add(int n,int m)
 {
  System.out.println(n+m);
 }
 public default void sub(int n,int m)
 {
 System.out.println( n-m);
 }
 public static void main(String args[])
 {
  System.out.println("main method");
  }
}

