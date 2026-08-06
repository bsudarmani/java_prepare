 import java.net.*;
 import java.io.*;
 
 public class TCP_Server_Socket_Demo
{ 
     public static void main(String [] args) throws   IOException
    {
 ServerSocket serverSocket=new ServerSocket(4040);
 
       while(true)
       {
          try
          {
             System.out.println("Waiting for Clients");
             Socket server = serverSocket.accept();
 
             System.out.println("Got a Client at "+server.
                                getPort());
 
             DataInputStream in =
                   new DataInputStream(server.getInputStream(
                                       ));
 
             System.out.println(in.readUTF());
 
             DataOutputStream out =
                  new DataOutputStream(server.
                                       getOutputStream());
             
             out.writeUTF(" Hey & Goodbye!");
 
             server.close();
          }
         catch(IOException  s)
          {
             System.out.println("ERROR !!!");
             break;
          }
       }
    }
 }
