import java.io.*;
import java.util.*;
import java.lang.*;
class Student
{
 int rollno;
 String name;
 void read()
 {
 Scanner s=new Scanner(System.in);
 //System.out.println("enter your rollno");
  rollno=s.nextInt();
 //System.out.println("enter your name");
 //name=s.nextLine();
 }
 void read2()
 {
Scanner s=new Scanner(System.in);
name=s.nextLine();
 }
void disp()
{
 System.out.println("roll no :" + rollno );
 System.out.println("name :" +name );
}
 public static void main(String args[])
 {
  Student s1=new Student();
 s1.read();
 s1.read2();
 s1.disp();
 }
}