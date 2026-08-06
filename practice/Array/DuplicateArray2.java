import java.util.Arrays;
import java.util.HashSet;
class DuplicateArray2
{
 public static void main(String args[])
 {
  int arr1[]={56,78,69,90,57,78};
  int arr2[]={89,78,88,79,79,90};
  for(int i=0;i<arr1.length;i++)
  {
   for(int j=0;j<arr2.length;j++)
   {
    if(arr1[i]==(arr2[j]))
       System.out.println((arr2[j]));
   }
  }
 }
}