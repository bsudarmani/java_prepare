import java.io.*;
import java.util.*;
import java.lang.*;
class Thismethod
{ 
 Thismethod(int num)
{
 this.red();
 System.out.println(num);
}
 void red()
 {
 System.out.println("red");
 this.m();
 }
 void m()
 {
 System.out.println("blue");
 }
void p()
{
System.out.println("p value");
p1();
}
void p1()
{
System.out.println("p1 value");
}
 public static void main(String args[])
 {
  Thismethod s=new Thismethod(5);
 Thismethod v1 = new Thismethod(6);
 v1.p();
  }
}