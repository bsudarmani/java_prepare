import java.io.*;
import java.util.*;
class UnicodeChar
{
 public static void main(String args[]) 
 {
  String str="heflo world";
  int index=str.codePointAt(1);
  System.out.println(index);
 int index1=str.codePointAt(2);
 System.out.println(index1);
 }
}