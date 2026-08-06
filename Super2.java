import java.io.*;
import java.util.*;
import java.lang.*;
class Cat
{
 String color="red";
}
class Dog extends Cat
{
 String color="blue";
 void space()
 {
 System.out.println(color);
 System.out.println(super.color);
 }
}
class Super2 extends Dog
{
 public static void main(String args[])
 {
 Super2 s=new Super2();
 s.space();
 }
}
