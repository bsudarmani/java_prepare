import java.lang.*;
import java.io.*;
import java.util.Arrays;
class RemoveArray
{
 public static void main(String args[])
 {
  int arr[]={67,89,57,88,58,46};
 System.out.println(Arrays.toString(arr));
   int remove=2;
  for(int i=remove;i<arr.length-1;i++)
  {
   arr[i]=arr[i+1];
  }
 System.out.println(Arrays.toString(arr));
 }
}