import java.lang.*;
import java.io.*;
import java.util.Arrays;
class EvenOddArray
{
 public static void main(String args[])
 {
  int num[]={87,79,57,46,70,83,76,99};
  int pos=0,neg=0,others=0;
  System.out.println(Arrays.toString(num));
  for(int i=0;i<num.length;i++)
 {
  if(num[i]%2==0)
    pos++;
  else if(num[i]%2!=0)
    neg++;
  else
    others++;
  }
System.out.println("Number of even  number:" + pos);
System.out.println("Number of odd  number:" + neg);
System.out.println("Number of fraction  number:" + others);

 }
}