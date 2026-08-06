import java.lang.*;
import java.io.*;
import java.util.Arrays;
class EqualsArray
{
 public static void find(int arr1[],int arr2[])
 { 
 boolean result=true;
  if(arr1.length==arr2.length)
  {
   for(int i=0;i<arr1.length;i++)
   {
    if(arr1[i]!=arr2[i])
    result=false;
    }
  }
 else
   {
    result=false;
   }
 if(result)
   System.out.println("both are same");
 else
   System.out.println("not same");
 }
 public static void main(String args[])
 {
  int arr1[]={57,48,69,8,90};
  int arr2[]={57,48,69,89,90};
  int arr3[]={57,48,69,89,90};
  find(arr1,arr2);
  find(arr2,arr3);
 }
}