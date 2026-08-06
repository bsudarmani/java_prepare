import java.lang.*;
import java.io.*;
import java.util.Arrays;
class LarDiffSmall
{
 public static void main(String args[])
 {
  int arr[]={46,68,90,99,89,70};
  int min=arr[0];
  int max=arr[0];
  for(int i=0;i<arr.length;i++)
  {
   if(arr[i]>max)
   max=arr[i];
   }
 System.out.println(max);
  for(int i=0;i<arr.length;i++)
  {
   if(arr[i]<min)
    min=arr[i];
  }
  System.out.println(min);
  System.out.println(diff : " + (max - min));  
 }
}