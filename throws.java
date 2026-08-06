import java.lang.*;
import java.util.*;
import java.io.*;
class Sample
{
 void read(int a,int b)
{
 int c=a/b;
}

}
class Nestexception
{
 public static void main(String args[])
 {
  try{
  Sample s=new Sample();
  s.read(10,0);
   }
 catch(ArithmeticException e)
 {
  System.out.println("ArithmeticException");
 }
}
}