import java.io.*;
import java.util.*;
import java.lang.*;
class Object
{
 int rollno;
 String name;
 Scanner i=new Scanner(System.in);
 void read()
 {
 rollno=i.nextInt();
 name=i.nextLine();
 }
void disp()
{
 name=i.nextLine();
 System.out.println(rollno + " " + name);
}
 
public static void main(String args[])
 {
  Object s=new  Object();
  Object s1=new  Object();
  //s1.rollno=s.rollno;
  //s1.name=s.name;
 s.read();
 s.disp();
 s1.disp();
 }
}