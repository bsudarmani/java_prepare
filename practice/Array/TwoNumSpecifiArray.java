import java.lang.*;
import java.io.*;
import java.util.Arrays;
class TwoNumSpecifiArray
{
 public static void main(String args[])
 {
 int arr[]={16,56,60,67,89};
 int num1=55;
 int num2=60;
 System.out.println(find(arr,num1,num2));
 }
 public static boolean find(int array[],int n1,int n2)
 {
  boolean t1=false;
  boolean t2=false;
  for(int arr:array)
  {
   
   if(arr==n1)
   {
   t1=true;
   }
   else if(arr == n2)
   {
   t2=true;
   }
  if(t1 && t2)
  return true;
  }
   return false;
 }
}