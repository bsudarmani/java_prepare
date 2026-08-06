import java.io.*;
import java.util.*;
import java.lang.*;
class Inherit
{
 void read()
 {
 System.out.println("read the Inherit");
 }
 void disp()
 {
 System.out.println("write the Inherit");
 }
}
class Inherit2 extends Inherit
{
void read()
 {
 System.out.println("read the Inherit2");
 }
 void disp()
 {
 System.out.println("write the Inherit2");
 }
}
class Inherit3 extends Inherit
{
void read()
 {
 System.out.println("read the Inherit3");
 }
 void disp()
 {
 System.out.println("write the Inherit3");
 }
}
class Inherit1 extends Inherit0
{
 public static void main(String args[])
 {
  Inherit1 I1=new Inherit1();
  I1.read();
  I1.disp();
 }
}