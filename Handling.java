import java.lang.*;
import java.io.*;
import java.util.*;
import java.lang.Exception;
class Test
{
 void msg()
 {
 System.out.println("this test msg");
 }
} 
class Test2 extends Test
{
 void msg()throws ArithmeticException
{
 System.out.println("this2 test msg");
 }
}
class Handling
{
 public static void main(String args[])
 {
  Test2 t2=new Test2();
  t2.msg();
 }
}
