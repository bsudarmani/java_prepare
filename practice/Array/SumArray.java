import java.lang.*;
import java.io.*;
import java.util.*;
class SumArray
{
 public static void main(String args[])
 {
   int array[]={23,47,90,78,809};
   int sum=0;
   for(int i=0;i<array.length-1;i++)
   {
    sum=sum+array[i];
   }
   System.out.println("sum:"+sum);  
 }
}