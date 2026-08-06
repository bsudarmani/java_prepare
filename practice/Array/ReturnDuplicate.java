import java.lang.*;
import java.io.*;
import java.util.Arrays;
class ReturnDuplicate
{
 public static void main(String args[])
 {
  int arr[]={54,54,90,90,78,78,9};
  System.out.println(find(arr));
 }
 public static int find(int arr[])
 {
 int index=0;
 for(int i=1;i<arr.length;i++)
 {
  if(arr[i]!=arr[0])
   arr[index++]=arr[i];
  //System.out.println("arr"+arr[index]);
  System.out.println(Arrays.toString(arr));
 }
 return index;
}
 
}