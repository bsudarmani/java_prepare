import java.lang.*;
import java.io.*;
import java.util.*;
abstract class Demo
{
 static String name="hello"; 
 int home=100;
 String mystr=" ";
 final int score=0;
 static void display()
 {
   System.out.println(name);
 }
 static int count=20;
 abstract void display1();
}
class Sample extends Demo
{
 @Override
 public void display1()
 {
 System.out.println("display");
 }
}
class AbstractDemo
{
 public static void main(String args[])
 {
  Sample s1=new Sample();
  s1.display1();
  System.out.println(s1.name);
  System.out.println(s1.count);
  System.out.println(s1.home);
   System.out.println(s1.mystr); 
   System.out.println(s1.score);
 s1.display();

 }
}