import java.util.Arrays;
class Secondlarest
{
 
 public static void  main(String args[])
 {
   int arr[]={35,57,89,90,79};
   System.out.println(Arrays.toString(arr));
  Arrays.sort(arr);
   int index=arr.length-1;
   if(index==arr.length-1)
   {
   index--;
   }
  System.out.println("Second largest:"+ arr[index]);
 }
}