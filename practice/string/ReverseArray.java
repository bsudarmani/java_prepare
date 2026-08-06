import java.util.*;
import java.io.*;
class ReverseArray
{
 public static void main(String args[])  
 {
  int arr[]={67,48,90,87,-1};
  int small=arr[0];
  int ssmall=arr[0];
  for(int i=0;i<arr.length;i++)
  {
   if(small>arr[i])
   {
 
   small=arr[i];
  System.out.println("if");
   }
  else if(small<ssmall && ssmall>arr[i])
   {
   ssmall=arr[i];
  System.out.println("else");
   }
  }
 System.out.println("first:"+small);
 System.out.println("second:"+ssmall);
 }
}