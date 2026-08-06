import  java.lang.*;
import  java.io.*;
import java.util.Arrays;
class InsertArr
{
 public static void main(String args[]) 
 {
   int arr[]={10,56,58,79,90,74};
   int index=2;
   int newvalue=5;
   System.out.println(Arrays.toString(arr));
   //for(int i=arr.length-1;i>index;i--)
  //{
   //arr[i]=arr[i-1];
   //arr[index]=newvalue;
  //}
 //arr[index]=newvalue;
  for(int i=0;i<arr.length-1;i++)
  {
   if(i==index)
   {
   arr[i]=newvalue;
   }
  }
  System.out.println(Arrays.toString(arr));
 }
}