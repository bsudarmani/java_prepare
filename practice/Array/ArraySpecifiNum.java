import java.lang.*;
import java.io.*;
import java.util.Arrays;
class  ArraySpecifiNum
{
  public static void main(String args[])
 {
 int arr[]={57,58,79,78};
 System.out.println(Arrays.toString(arr));
 System.out.println(ArraySpecifiNum.find(arr));

 }
 public static boolean find(int arr[])
 {
  for(int n:arr)
  {
  if(n== 0 || n==-1)
   {
   return false;
   
   }
  }
 return false;
 }
}