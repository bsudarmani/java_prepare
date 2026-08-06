import java.lang.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
class CommonArray
{
 public static void main(String args[])
 {
  int arr1[]={75,56,69,90,90}; 
  int arr2[]={75,56,69,80,90};
  int arr3[]={75,56,69,60,90};
  ArrayList list=new ArrayList();
  int i=0,j=0,z=0;
  if(i<arr1.length && j<arr2.length && z<arr3.length )
 {
  while(arr1[i]==arr2[j] && arr2[j]==arr3[z])
  {
  list.add(arr1[i]);
  i++;
  j++;
  z++;
   }
  }
 else
 {
  System.out.println("Array is empty "); 
 }
  System.out.println(list);
 }
}

