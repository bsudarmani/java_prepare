import java.util.*;
import java.io.*;
import java.lang.*;
class This
{
 int rollno;
 String name;
 This(int rollno,String name)
 {
 this.rollno=rollno;
 this.name=name;
 }
 void read()
 {
 System.out.println( rollno + "   " + "    " +  name);
 }
public static void main(String args[])
{
 This i=new This(41,"sudar");
 i.read();
}
}