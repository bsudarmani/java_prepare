import java.io.*;
import java.lang.*;
import java.util.*;
class StringDemo
{
 public static void main(String args[])
 {
  //String s1="suba";
  //Object s1="kava";
 //System.out.println(s1);
 //System.out.println(s1);
  Scanner sc=new Scanner(System.in);
  String names;
  names=sc.next();
 switch(names)
 {
  case "hello":
      System.out.println("hello");
      break;
  case "world":
      System.out.println("world");
     break;
  case "hii":
      System.out.println("hii");
     break;
  default:
      System.out.println("default");
      break;
 }
 }
}