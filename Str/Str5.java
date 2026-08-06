import java.io.*;
import java.util.*;
import java.lang.*;
class Str5
{
 public static void main(String args[])
 {
 //Text proceesing
  String s1="sudarmani is good boy";
  System.out.println(s1.matches("\\w{8}:\\w{1}:\\w{3}:w{2}"));
  System.out.println(s1.replace('o','e'));
  System.out.println(s1.replace("oo","uu"));
  System.out.println(s1.replaceAll("sudarmani","sanjeevi"));
    System.out.println(s1.replaceAll("\\s","--"));
    System.out.println(s1.replaceFirst("\\s","*"));
   String[] s2=s1.split(" ");
   for(String s3:s2)
   { 
    System.out.println(s3);
    }
  String[] s4=s1.split(" " ,2);
   for(String s5:s4)
    {
     System.out.println(s5);
    }
 System.out.println(s1.contains("sudarmani"));
 int num1=5;
 String str=String.valueOf(num1);
   System.out.println(str+5);
    System.out.println(num1+5);
  System.out.println(s1.join("--","18","01","2006"));
 
 }
}