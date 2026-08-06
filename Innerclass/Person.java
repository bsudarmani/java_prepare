class Mobile
{
public void call()
 {
  System.out.println("mobile call");
 }
}
public class Person 
{
 public static void main(String args[])
 {
  Mobile m1=new Mobile();
 // Mobile m2=new Mobile()
  //{
  // public void call()
  // {
  //  System.out.println("Person call");
  // }
 // };
 //m2.call();
 //m1.call();
   Runnable r=new Runnable()
   {
   public void run()
    {
     for(int i=0;i<5;i++)
      System.out.println("main"+i);
    }
   };
  Thread t=new Thread(r);
  t.start();
  for(int i=0;i<5;i++)
  System.out.println("child"+i);

 }
}