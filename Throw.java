import java.lang.*;
import java.util.*;
import java.io.*;
class Sample
{
 void read(int a,int b)
{

 try{
 int c=a/b;
 throw new ArithmeticException();
 }
catch(ArithmeticException e)
{
 System.out.println("sample block");
 throw new NullPointerException();
}
}

}
class Throw
{
 public static void main(String args[])
 {
  try{
  Sample s=new Sample();
  s.read(10,0);
   }
 catch(NullPointerException e)
 {
  System.out.println("nullPointerException");
 }
}
}