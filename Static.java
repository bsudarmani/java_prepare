import java.util.*;
import java.lang.*;
import java.io.*;
class Static
{
 int num,roll;
 String name;
 static String college="psr";
 /*static void read()
 {
  college="akdr";
 }*/
Static(int  roll,String na)
{
 num=roll;
 name=na;
}
void disp()
{
System.out.println(num+name+college);
}
public static void main(String args[])
{
 Static c=new Static(43,"thangam");
  //c.read();
  c.disp();
}
}
 
 