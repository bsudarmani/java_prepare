import java.io.*;
import java.util.*;
import java.lang.*;
interface Print
{
void read();
}
class Interface implements Print
{
public void read()
 { 
  System.out.println("interface");
 }
public static void main(String args[])
{
 Interface i=new Interface();
 i.read();
}
}