//normal inner class
public class College
{
 int fees=1000;
 String name="sudar";
 public static void  main(String args[])
 {
  College principle =new College();
   College.Dept hod=principle.new Dept();
  //hod.function();
  principle.meetingHod();
 }
 void meetingHod()
 {
 System.out.println("meeting hods");
 Dept d=new Dept();
 d.function();
 }
class Dept
 {
  int fees=3000;
  void function()
   {
    System.out.println("welcome party");
    System.out.println(College.this.fees);
    System.out.println(name);
   }
 }
}