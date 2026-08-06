import java.lang.*;
import java.util.*;
import java.io.*;
class Newthread extends Thread
{
 public  void run()
 {
  for(int i=0;i<10;i++)
  {
   System.out.println("super class"+i);
  }
 }
}
class T2
{
 public static void main(String args[])
 {
  Newthread t1=new Newthread();
  //getState();
  System.out.println(t1.getState());
  System.out.println("id :"+t1.getId());
  System.out.println("name ""+t1.getName());
  //start();
  t1.start();
  System.out.println(t1.getState());
  for(int i=0;i<10;i++)
  {
   System.out.println("sub class"+i);
  }
  System.out.println(t1.getState());
 }
}