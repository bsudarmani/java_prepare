import java.lang.*;
import java.io.*;
import java.util.Arrays;
class RemoveDupReturnArray
{
 public static void main(String args[])
 {
  int arr[]={10,10,20,20,30,30,30};
  System.out.println(find(arr));
 }
 public static int find(int arr[])
 {
  int index=0;
  for(int i=0;i<arr.length;i++)
  {
  for(int j=i+1;j<arr.length;j++)
  {
  if(arr[i]==arr[j])
   System.out.println(arr[j]);
  }
  }
  return index;
 }
}
