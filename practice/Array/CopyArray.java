import java.util.Arrays;
class CopyArray
{
 public static void main(String args[])
 {
  int arr[]=new int[]{45,67,87,89,90};
  int arr2[]=new int[arr.length];
  for(int i=0;i<arr.length;i++)
  {
   arr2[i]=arr[i];
  }
  System.out.println(Arrays.toString(arr2)); 
 }
}