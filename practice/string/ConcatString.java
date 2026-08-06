import java.io.*;
import java.util.*;
class ConcatString
{
 public static void main(String args[])
 {
  String name="hello world";
  String name1="hello world";
   String fname=name+name1;
  String fname1=name.concat(name1);
  System.out.println(fname);
 System.out.println(fname1);
 }
} 
