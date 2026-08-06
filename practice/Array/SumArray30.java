import java.lang.*;
import java.io.*;
import java.util.Arrays;
class SumArray30
{
 public   static void main(String args[])
 {
 int arr[]={46,10,10,10,84,10};
 int search_num=10;
 int sum_array=30;
 System.out.println(find(arr,search_num,sum_array));
 }
 public static boolean find(int array[],int se_num,int su_num)
 {
 int sum=0;
 for(int arr:array)
 {
  if(arr==se_num)
  {
  sum+=se_num;
  }
 }
if(sum==su_num)
 return true;
else
 return false;
 }
}