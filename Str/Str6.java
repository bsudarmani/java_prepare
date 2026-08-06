import java.lang.*;
import java.util.*;
import java.io.*;
class Str6
{
 public static void main(String args[])
 {
  //string buffer
 StringBuffer s1=new StringBuffer("hii java");
 s1.append("php");
   System.out.println(s1);
 //s1.reverse();
   System.out.println(s1);
 s1.replace(4,5,"vaa");
  System.out.println(s1);
 s1.insert(0,"hello");
  System.out.println(s1);
 s1.replace(0,5," ");
   System.out.println(s1.strip());

 } 
}