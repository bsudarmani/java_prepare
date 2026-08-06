import java.lang.*;
import java.util.*;
import java.io.*;
class  InsertArray
{
 public static void main(String args[])
 {
  int arr[]={23,45,69,90,68,45};
  System.out.println(Arrays.toString(arr));
  int newvalue=5;
  int index=1;
  for(int i=arr.length-1;i>index;i--)
  {
   arr[i]=arr[i-1];
  }
  arr[index]=newvalue;
   System.out.println(Arrays.toString(arr));
 }
}
