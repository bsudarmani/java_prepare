import java.io.*;
import java.util.*;
class Charobject
{
 public static void main(String args[])
 {
 char name[]=new char[] {1,2,3,4,5};
 String arr=String.copyValueOf(name,1,4);
 System.out.println("arr:"+arr);
 }
}