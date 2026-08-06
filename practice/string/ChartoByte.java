import java.io.*;
import java.util.*;
class ChartoByte
{
 public static void main(String args[])
 {
  String name="Hello world";
  byte str[]=name.getBytes();
  String name1=new String(str);
  System.out.println(name1);
 }
}