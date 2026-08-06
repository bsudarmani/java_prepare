import java.io.*;
import java.util.*;
import java.lang.*;
class Wrapper
{
 public static void main(String args[])
 {
 int a=20;
 Wrapper i=Wrapper.valueof(a);
 Wrapper j=Wrapper.valueof(a);
 System.out.println(a+" "+i+" "+" "+j);
 }
}