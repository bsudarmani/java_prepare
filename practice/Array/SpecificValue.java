import java.lang.*;
import java.util.Arrays;
import java.io.*;
class SpecificValue
{
 public static void main(String args[])
 {
  int arr[]={56,57,79,50,90,78};
  int value=99,result=0;
  for(int i=0;i<arr.length;i++)
 {
  if(arr[i]==value)
   result=1;
 }
 if(result==0)
  System.out.println("not present");
else
 System.out.println("present");
 }
}