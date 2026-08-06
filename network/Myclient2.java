import java.io.*;
import java.net.*;
class Myclient2
{
public static void main(String args[])
{
 try{
 Socket s=new Socket("localhost",6000);
 DataInputStream din=new DataInputStream(s.getInputStream());
 DataOutputStream dos=new DataOutputStream(s.getOutputStream());
 BufferedReader db=new BufferedReader(new InputStreamReader(System.in));
 String str="";
 String str1="";
 while(!str.equals("stop"))
 {
 str=db.readLine();
 dos.writeUTF(str);
 dos.flush();
 str1=din.readUTF();
 System.out.println("server says"+str1);
 }
dos.close();
s.close();
}
catch(Exception e)
{
 System.out.println("err");
}
}
}