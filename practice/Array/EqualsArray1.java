import java.io.*;
import java.lang.*;
import java.util.Arrays;
class EqualsArray1
{
 public static void find(int array1[],int array2[])
 {
  boolean result=true;
  if(array1.length==array2.length)
   {
    for(int i=0;i<array1.length;i++)
    {
     if(array1[i]!=array2[i])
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
  int arr1[]={56,58,70,99,90};
  int arr2[]={56,58,70,90,99};
  int arr3[]={56,58,70,99,90};
  find(arr1,arr2);
  find(arr1,arr3);
 }
}