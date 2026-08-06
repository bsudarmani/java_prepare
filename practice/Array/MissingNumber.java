import java.lang.*;
import java.io.*;
import java.util.Arrays;
class MissingNumber
{
 public static void main(String args[])
 {
 int array[]={7,9,10,11};
 int total=5;
 int expext_num=total*((total+1)/2);
 int sum=0;
 for(int i:array)
 {
 sum+=i;
 }
 System.out.println(expext_num-sum);
 }
}