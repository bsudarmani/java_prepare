import java.util.Arrays;
class DuplicateArray
{
 public static void main(String args[])
 {
 int arr[]={26,57,26,68,79,90,68};
 for(int i=0;i<arr.length;i++)
  {
   for(int j=i+1;j<arr.length;j++)
   {
     if(arr[i]==arr[j])
     System.out.println("repeated:"+arr[i]);
   }
  }
 }
}