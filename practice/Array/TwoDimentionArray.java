import java.lang.*;
import java.io.*;
import java.util.Arrays;
import java.util.Scanner;
class TwoDimentionArray
{
 public static void main(String args[])
 {
  int m,n,i,j;
  Scanner sc=new Scanner(System.in);
  System.out.println("Input number row of array");
  m=sc.nextInt();
  System.out.println("Input number col of array");
  n=sc.nextInt();
  int arr1[][]=new int [m][n];
  int arr2[][]=new int [m][n];
  int sum[][]=new int[m][n];
  System.out.println("Input the element of first matrix");
   for(i=0;i<m;i++)
   {
    for(j=0;j<n;j++)
    {
     arr1[i][j]=sc.nextInt();
    }
   }
  System.out.println("Input the element of second matrix");
  for(i=0;i<m;i++)
    {
     for(j=0;j<n;j++) 
     {
     arr2[i][j]=sc.nextInt();
     }
    }
  for(i=0;i<m;i++)
  {
   for(j=0;j<n;j++)
   {
    sum[i][j]=arr1[i][j]+arr2[i][j];
    }
  }
  System.out.println("Sum of array");
  for(i=0;i<m;i++)
  {
   for(j=0;j<n;j++)
   {
    System.out.println(sum[i][j]);
    }
  }
 }
}