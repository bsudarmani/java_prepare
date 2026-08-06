import java.lang.*;
import java.io.*;
import java.util.Arrays;
class RemoveDuplicateArray
{
 public static void find(int arr[])
 {
 int arrlen=arr.length;
 for(int i=0;i<arr.length;i++)
  {
  for(int j=i+1;j<arr.length;j++)
   {
    if(arr[i]==arr[j])
     {
      arr[j]=arr[arrlen-1];
      arrlen--;
      j--;
     }
   }
  }
  int array[]=Arrays.copyOf(arr,arrlen);

 for(int i=0;i<array.length;i++)
 {
 System.out.println(array[i]);
 }
 }
 public static void main(String args[])
 {
  int arr[]={46,68,90,89,90};
  find(arr);
 }
}