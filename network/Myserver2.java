import java.io.*;
import java.net.*;
class Myserver2
{
public static void main(String args[])
{
 try{
 ServerSocket ss=new ServerSocket(6000);
 Socket s=ss.accept();
 DataInputStream dis=new DataInputStream(s.getInputStream());
 DataOutputStream dos=new DataOutputStream(s.getOutputStream());
 BufferedReader db=new BufferedReader(new InputStreamReader(System.in));
 String str1="";
 String str2="";
 while(!str1.equals("stop"))
 {
  str1=db.readLine();
  dos.writeUTF(str1);
  dos.flush();
  str2=dis.readUTF();
  System.out.println("client says"+str2);
 }
 dis.close();
 s.close();
 }
catch(Exception e)
{
 System.out.println("err");
}
}
}