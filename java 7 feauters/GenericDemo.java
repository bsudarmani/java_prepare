import java.lang.*;
import java.util.*;
import java.io.*;
class GenericClass
{
 GenericClass(GenericClass g)
 {
 System.out.println(g);
 }
}
class GenericDemo
{
 public static void main(String args[])
 {
  GenericClass <String> cd=new GenericClass <String>("sud");
 }
}