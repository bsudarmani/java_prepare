import java.io.*;
import java.util.*;
 interface Demo
{
 public void disp();
 public void exam();
 default void get()
 {
 System.out.println("default method");
 }
}
 interface Demo2 extends Demo
{
 public String name=" ";
 final int sum=10;

}
class InterfaceDemo implements Demo,Demo2
{
 public void disp()
 {
 System.out.println("disp method");
 }
 public void exam()
 {
 System.out.println("exam method");
 }
 public static void main(String args[])
 {
  Demo2 obj1=new InterfaceDemo();
 obj1.get();
 obj1.disp();
 obj1.exam();
 System.out.println(obj1.sum);
 System.out.println(obj1.name);
 }
}