import java.util.Arrays;
import java.io.*;
public class Arrays2
{
   public static void main(String args[])
   {
      String str[] = {"anu","veni","zero","banu","suba"};
      for(String s:str)
         System.out.println(s);
         Arrays.sort(str);
         System.out.println("after sort");
         for(String s2:str)
         System.out.println(s2);
         //comparator using
         System.out.println("comparator using");
        ComparatorDemo cd=new ComparatorDemo();
         Arrays.sort(str,cd);
         for(String s3:str)
          System.out.println(s3);
   }
}