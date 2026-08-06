import java.util.Arrays;
import java.util.Scanner;
interface Staff
{
public void delete();
}

class Lab2 
{
Scanner sc=new Scanner(System.in);
 int num=sc.nextInt();
 int arr[]=new int[num];
void delete()
 {
 System.out.println("enter the delete number");
 int value=sc.nextInt();
  for(int i=0;i<arr.length;i++)
   {
   if(arr[i]==value)
    arr[i]=arr[i+1];
   }
  System.out.println(Arrays.toString(arr));
 }
}

class Lab1 extends Lab2 
{
 
  void insert()
  {  
  System.out.println("enter the number:");
  for(int i=0;i<arr.length;i++)
  {
  arr[i]=sc.nextInt();
  }
  System.out.println(Arrays.toString(arr));
  System.out.println("enter the number insert the array");
  int newvalue=sc.nextInt();
  System.out.println("enter the index");
  int index=sc.nextInt();
  for(int i=arr.length-1;i>index;i--)
  {
   arr[i]=arr[i-1];
  } 
 arr[index]=newvalue;
  System.out.println(Arrays.toString(arr));
  }
 public static void main(String args[])
 {
 System.out.println("Enter the no of  in array");
  Lab1 l1=new Lab1();
  l1.insert(); 
  l1.delete();
 }
}
   