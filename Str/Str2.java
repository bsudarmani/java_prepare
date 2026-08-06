import java.util.*;
import java.lang.*;
import java.io.*;
class Str2
{
 public static void main(String args[])
 {
 //searching method
  String s1="java php";
  String s2="php java";
 /*System.out.println(s1.indexOf('a'));
 System.out.println(s2.indexOf('p'));
 System.out.println(s1.lastIndexOf('a'));
 System.out.println(s2.lastIndexOf('h'));*/
 System.out.println(s1.indexOf("php"));
 System.out.println(s2.indexOf("java"));
 System.out.println(s1.lastIndexOf("java"));
System.out.println(s2.lastIndexOf("java"));
  System.out.println(s1.indexOf('h',4));
  System.out.println(s2.indexOf('a',5));
  System.out.println(s1.lastIndexOf('j',5));
  System.out.println(s2.lastIndexOf('h',5));
 }
}