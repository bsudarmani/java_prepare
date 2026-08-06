import java.io.*;
import java.util.*;
class ReplaceString
{
 public static void main(String args[])
 {
  String str="  This is a java program  ";
  String str2=str.replace('a','e');
  System.out.println("str2:"+str2); 
 // substring
  String str3=str.substring(1,8);
  System.out.println("str3:"+str3);
 //trim
  String str4=str.trim();
 System.out.println(str4);
  }
}