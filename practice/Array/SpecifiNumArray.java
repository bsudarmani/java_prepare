import  java.lang.*;
import java.io.*;
import java.util.Arrays;
class SpecifiNumArray
{
 public static void main(String args[])
 {
  int arr[]={68,45,37,69,50};
  System.out.println(Arrays.toString(arr));
 System.out.println(find(arr));
 }
 public static boolean find(int array[])
 {
  boolean t1=false;
  boolean t2=false;
  for(int arr:array)
  {
  if(arr==-1)
   {
   t1=false;
   }
   if(arr==0)
   {
   t2=false;
   }
  if(t1 && t2)
   return false;
  }
 return true;
 }
}