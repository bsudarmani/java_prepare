public class Student 
{
 public static void main(String args[])
 {
  //Lambda void 
  //College c=()->System.out.println("hii");
  //c.add();
   //Lambda 2 para
  //College c1=(n,m)->{System.out.println(n*m);};
  //c1.sub(6,10);
  //Lambda int 
  //College c1=(n,m)->{return(n*m);};
   College c1=(n,m)->(n*m);
  System.out.println(c1.mul(10,10));
 
 }
}