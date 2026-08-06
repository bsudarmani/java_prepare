class College1
{
 static String name="sudar";
 int fees=1200;
 public static void main(String args[])
 {
  System.out.println("main method");
  College1 c1=new College1();
  c1.createCourse();
 }
 public static void  createCourse()
 {
  System.out.println("start method");
  class Dept1
  {
   void dept(int salary)
   {
    System.out.println("dept course");
   //System.out.println(fees);
   System.out.println(name);
   System.out.println(salary);
   }
  }
  Dept1 d=new Dept1();
  d.dept(1000);
}
}
