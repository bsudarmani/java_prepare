import java.io.*;
import java.net.*;
class Myserver1
{
public static void main(String args[])
{
 try{
 ServerSocket s1=new ServerSocket(5000);
 Socket ss=s1.accept();
 DataInputStream dis=new DataInputStream(ss.getInputStream());
 String str=(String)dis.readUTF();
 System.out.println(" msg: "+str);
 s1.close();
 }
catch(Exception e)
{
System.out.println("error");
}
}
}