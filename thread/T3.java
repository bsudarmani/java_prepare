import java.lang.*;
import java.io.*;
import java.util.*;
class Demothread extends Thread
{
 public void run()
 {
   for(int i=0;i<10;i++)
   {
   try{
   Thread.sleep(1000);
 System.out.println("Run the main class");
    }
   catch(InterruptedException e)
   {
   System.out.println("Run the main class");
   }
   }
 }
}
class T3
{
 public static void main(String args[])throws InterruptedException
 {
  Demothread t3=new Demothread();
  t3.start();
  t3.interrupt();
  System.out.println("state ::"+t3.getState());
  System.out.println("name ::"+t3.getName());
  System.out.println("Id  ::"+t3.getId());
  t3.setName("sitha");
  System.out.println("name :: "+t3.getName());
  System.out.println("Id :: " +t3.getId());
  //t3.setPriority(1);
  for(int i=0;i<10;i++)
  {
   System.out.println("sub class");
  }
  System.out.println("State ::"+ t3.getState());
 }
}