//not work the code
public class LambdaThread extends Runnable
{
 public static void main(String args[])
 {
  Thread st=new Thread(
  {
   () ->
    {
     for(int i=0;i<10;i++)
      {
      System.out.println("parent:"+i);
      }
    }
  } 
 );
  st.start();
 for(int i=0;i<10;i++)
  System.out.println("child: "+i);
 }
}