import java.io.*;
import java.util.*;
import java.lang.*;
abstract class Abstract
{
 abstract void read();
}
class Abstract1 extends Abstract
{
void read()
{
 System.out.println("Abstract class");
}
public static void main(String args[])
{
Abstract1 a=new Abstract1();
a.read();
}
}