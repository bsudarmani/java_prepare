import java.io.*;
import java.net.*;
class Myclient1
{
public static void main(String args[])
{
 try
 {
  Socket s1=new Socket("localhost",5000);
  DataOutputStream d1=new DataOutputStream(s1.getOutputStream());
  d1.writeUTF("hello server Im client connected");
  d1.flush();
  d1.close();
  s1.close();
 }
 catch(Exception e)
 {
 System.out.println("error");
 }
}
}
  