import java.io.*;
import java.util.*;
class InvalidEmailAndPassword extends  Exception
{
InvalidEmailAndPassword(String str)
 {
 super(str);
 }
}

class Main
{
 String email="bsudar045@gmail.com";
 int password=1234567;
 Scanner sc=new Scanner(System.in);
 public void validate(String email2,int password2)throws InvalidEmailAndPassword
 { 
  if(email2.equals(email) && password == password2)
   {
  throw new InvalidEmailAndPassword("your email & password correct");
    }
  else
   {
  throw new InvalidEmailAndPassword("your email & password Incorrect");
   }
 }
 void input()
 {
  System.out.println("enter your email");
  String email2=sc.next();
  System.out.println("enter your password");
  int password2=sc.nextInt();
  try{
     this.validate(email2,password2);
     }
  catch(InvalidEmailAndPassword e)
  {
  System.out.println(e.getMessage());
  }
finally
 {
  System.out.println("''One time check your username and password''");
 }
 }
}
class Lab3
{
 public static void main(String args[])
 {
 Main m1=new Main();
 m1.input();
 }
}