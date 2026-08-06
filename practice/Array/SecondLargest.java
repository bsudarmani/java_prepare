import java.lang.*;
import java.util.Arrays;
import java.io.*;
class SecondLargest
{
 public static int  find(int arr[])
 {
 System.out.println("Array:"+Arrays.toString(arr));
 Arrays.sort(arr);
 System.out.println("sorted Array:"+Arrays.toString(arr));
 return arr[arr.length-3];
 }
 
 public static void main(String args[])
 {
  int arr[]={68,69,70,47,99};
  int arr2[]={57,49,80,90,99};
  System.out.println("third largest:"+SecondLargest.find(arr));
  System.out.println("third largest:"+SecondLargest.find(arr2)); 
 }
}
  
