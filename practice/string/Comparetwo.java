import java.io.*;
import java.util.*;
class Comparetwo
{
 public static void main(String args[])
 {
 String name="hello world";
 String name1="Hello world";
 int num=name.compareToIgnoreCase(name1);
 if(num<0)
 {
 System.out.println(name + " is less than "+ name1);
 }
 else if(num==0)
 {
 System.out.println(name + " is equal to " + name1);
 }
else
 {
 System.out.println(name + " is greater than " + name1);
 }
  }
}