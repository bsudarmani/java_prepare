import java.io.*;
import java.util.*;
class SpecificTwostring
{
 public static void main(String args[])
 {
  String name="hello world";
  String name2="hello world";
  //System.out.println(name.equals(name2));
  //System.out.println(name.equalsIgnoreCase(name2));
 //charsequence
 System.out.println(name.contentEquals(name2));
 System.out.println(name2.contentEquals(name));
 }
}