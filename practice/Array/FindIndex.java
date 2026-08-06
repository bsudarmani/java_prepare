import java.lang.*;
class FindIndex
{
 public static void main(String args[])
 {
  int arr[]={57,50,68,79,90,79};
  int index=2;
  for(int i=0;i<arr.length;i++)
  {
    if(i==index) 
     System.out.println("value  : "+  arr[i]);
  }
 }
}