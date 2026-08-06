import java.util.Scanner;
import java.lang.System;
public class AssertDemo {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
        int num=sc.nextInt();
    try{
        assert(num==10):test();
       }
    catch(AssertionError ae)
      {
        System.out.println("num is 10");
      }

    }
  public static int test()
  {
   return 1235;
  }
}
