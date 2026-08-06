import java.net.*;
 import java.io.*;
 
 public class TCP_Client_Socket_Demo {
 
 public static void main(String [] args)
    {
       String server="127.0.0.1";
       int port = 4040;
       try
       {
          System.out.println("Try to connect with SERVER!!!");
          Socket client = new Socket(server, port);
          System.out.println("Connected with SERVER !!! ");
 
          OutputStream outServer = client.getOutputStream();
          DataOutputStream outStream = new DataOutputStream(outServer);
 
          outStream.writeUTF("Message from Client [ "+ client.getLocalSocketAddress()+" ]")  ;                                       
          InputStream inServer = client.getInputStream();
          DataInputStream in =new DataInputStream(inServer);
          System.out.println("Message from SERVER" + in.readUTF());
          client.close();
       }
    catch(IOException e)
       {
          e.printStackTrace();
       }
    }
 }