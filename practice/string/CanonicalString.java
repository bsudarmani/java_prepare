import java.util.*;
import java.io.*;
class CanonicalString
{
 public static void main(String args[])
 {
  String str1="java program";
  String str2=new StringBuffer("java").append("program").toString();
  String str3=str1.intern();
  System.out.println("=="+ (str1==str2));
  System.out.println("=="+ (str2==str3)); 
  System.out.println("=="+ (str1==str3));
 }
}