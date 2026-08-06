import java.lang.*;
import java.io.*;
import java.util.Arrays;
class RemoveReturnArray
{
 public static void main(String args[])
 {
  int arr[]={45,45,67,67,90,90,80,80};
  System.out.println(find(arr));
 }
 public static int find(int array[])
 {
  int index=1;
 for(int i=1;i<array.length;i++)
 {
  if(array[i]==array[index-1])
  array[index++]=array[i];
 }
return index;
 }
}