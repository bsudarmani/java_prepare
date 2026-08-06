import java.util.Arrays;
import java.io.*;
import java.lang.*;
class SumArr
{
 public static void main(String args[])
 {
 int arr[]={56,47,79,80,75,90};
  int sum=0,avg=0;
 for(int i=0;i<arr.length-1;i++)
 {
  sum=sum+arr[i];
 } 
 System.out.println("sum:"+sum);
 avg=sum/arr.length;
 System.out.println("avg:"+avg);
 }
}