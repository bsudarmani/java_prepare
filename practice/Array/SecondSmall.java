import java.lang.*;
import java.io.*;
import java.util.Arrays;
class SecondSmall
{
 public static int smallest(int array[])
 { 
  int smallest=Integer.MAX_VALUE;
  int s_smallest=Integer.MAX_VALUE;
  System.out.println(Arrays.toString(array));
  for(int i=0;i<array.length;i++)
  {
   if(array[i]<smallest)
    {
   smallest=array[i];
    }
 
    else if (array[i]>smallest && array[i]<s_smallest)
    {
    s_smallest=array[i];
    }
  }
 System.out.println(s_smallest);
  //Arrays.sort(array);
  //System.out.println(Arrays.toString(array));
 return 0;
 }


 public static void main(String args[])
 {
  int arr[]={67,79,90,99,45};
  System.out.println(SecondSmall.smallest(arr));
 }
}
