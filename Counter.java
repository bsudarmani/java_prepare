import java.io.*;
import java.util.*;
import java.lang.*;
class Counter
{
 static int count=1;
 static void read()
 {
   System.out.println("count"+count);
   count++;
 }
 public static void main(String args[])
 {
  Counter c=new Counter();
  read();
  Counter c1=new Counter();
  read();
  Counter c2=new Counter();
  read();
  }
}