import java.io.*;
import java.util.*;
class UnicodePointBefore
{
 public static void main(String args[])
 {
 String name="welcome";
 int index1=name.codePointBefore(1);
 int index2=name.codePointBefore(2);
 System.out.println(index1);
 System.out.println(index2);
 }
}
