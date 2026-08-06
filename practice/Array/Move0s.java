import java.lang.*;
import java.io.*;
import java.util.Arrays;
class Move0s
{
 public static void main(String args[])
 {
  int arr[]={0,0,4,0,9,0,6,7,00};
  System.out.println(Arrays.toString(arr));
  int i=0;
  for(int j=0,l=arr.length;j<l;)
  {
    if(arr[j]==0)
   {
     j++;
   }
   else
    {
    int temp=arr[i];
    arr[i]=arr[j];
    arr[j]=temp;
    i++;
    j++;
    }
  }
  while(i<arr.length)
 {
  arr[i++]=0;
 }
  System.out.println(Arrays.toString(arr));
 }
}