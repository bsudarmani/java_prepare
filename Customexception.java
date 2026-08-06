import java.lang.*;
import java.io.*;
import java.util.*;
import java.Exception;
class SampleException extends Exception
{
 SampleException(int age)
 {
 System.out.println("my age is " + age);
 }
 void read(int age)
 {
 if(age>18)
 {
 try{
  throw new SampleException(age);
 }
 catch(Exception e)
 {
 System.out.println("exception");
 } 
 }
 }
}
class Customexception
{
public static void main(String args[])
 {
 SampleException s=new SampleException();
 s.read(15);
 }
}