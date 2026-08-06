import java.util.*;
import java.io.*;
import java.lang.*;
// thread job
class New extends Thread
{
 public void run()
 {
  System.out.println("run the thread");
 }
}
class T1
{
 public  static void main(String args[])
 {
  New n1=new New();
  n1.run();
 }
} 