import java.util.Arrays;
class DeleteArr
{
public static void main(String args[])
 {
 int arr[]={25,57,78,80,68,60};
 int remove=80;
  for(int i=0;i<arr.length-1;i++)
  {
   if(arr[i]==remove)
   {
    arr[i]=arr[i+1];
   }
  }
 System.out.println(Arrays.toString(arr));
 }
}