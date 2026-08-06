import java.util.*;
import java.io.*;
import java.lang.*;
class Sample
{
 void read()
 {
 try
  {
 int a=10,b=1,c;
 c=a/b;
 System.out.println("c value "+ c);
 try{
   if(b==1)
   a=a/0;
    }
 catch(ArithmeticException e)
 {
 System.out.println("inside block");
 } 
 }
catch(ArithmeticException e)
 {
System.out.println("outside block");
 }
  }
 }
class NestExe
{
 public  static void main(String args[])
 {
  Sample s=new Sample();
 s.read();
 }
}