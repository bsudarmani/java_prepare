import java.lang.*;
import java.io.*;
import java.util.Arrays;
class LarAvgSmall
{
 public static void main(String args[])
 {
  int arr[]={68,56,80,89,90};
  int min=arr[0];
  int max=arr[0];
  int sum=0;
 for(int i=0;i<arr.length;i++)
 {
  if(arr[i]>max)
  max=arr[i];
 }
  System.out.println(max);
  for(int i=0;i<arr.length;i++)
 {
  if(arr[i]<min)
  min=arr[i];
 }
 System.out.println(min);
  for(int i=0;i<arr.length;i++)
 {
  sum+=arr[i];
 }
 System.out.println(sum);
 int avg=(sum-max-min)/(arr.length-2);
 System.out.println("avg:"+ avg);
 }
}