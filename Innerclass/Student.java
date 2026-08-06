public class Student
{
 public static void main(String args[])
 {
  Student.mark sm=new Student.Mark();
  sm.sub1();
 }
 static class Mark
 {
  public int sub1()
  {
   System.out.println("sub1");
  }
 }
}