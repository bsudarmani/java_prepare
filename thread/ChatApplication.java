import java.util.*;
import java.io.*;
class ChatApplication
{
 public static void main(String args[])
 { 
   ChatRoom chatroom=new ChatRoom();
   User user1=new User("sudar",chatroom);
   User user2=new User("mani",chatroom);
   user1.start(); 
   user2.start();
 }
}
class User extends Thread
{
 String name;
 ChatRoom chat;
 User(String name,ChatRoom chat)
 {
 this.name=name;
 this.chat=chat;
 } 
 public void run()
 {
 for(int i=0;i<5;i++)
{
  try
  {
  Thread.sleep(1000);
  chat.sendMessage("hello from " + name + " message"+(i + 1),name );
  }
 catch(InterruptedException e)
 {
   e.printStackTrace();
 }
 }
}
}
class ChatRoom
{
 public synchronized void sendMessage(String message,String name)
 {
   System.out.println(name + ":"+ message);
 }
}
 