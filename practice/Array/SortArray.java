import java.lang.*;
import java.io.*;
import java.util.Arrays;
class SortArray
{
 public  static void main(String args[])
 {
   int array[]={34,8,30,90,58,78};
   String array1[]={"suba","anu","banu","zero","bobby"};
   System.out.println(Arrays.toString(array));
   Arrays.sort(array);
   System.out.println(Arrays.toString(array));
   System.out.println(Arrays.toString(array1));
   Arrays.sort(array1);
  System.out.println(Arrays.toString(array1));
 }
}