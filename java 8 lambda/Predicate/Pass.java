import java.util.function.Predicate;
class Pass
{
 public static void main(String args[])
 {
  int arr[]={10,38,48,59,9};
  Predicate<Integer>  p=no->no%2==0;
  Predicate<Integer> p1=no->no>10;
  /*for(int i=0;i<arr.length;i++)
  { 
   System.out.println("p : "+p.test(arr[i]));
  }
  for(int i=0;i<arr.length;i++)
  {
   System.out.println("p1 :"+p1.test(arr[i])); 
  }*/
   //check(p.and(p1),arr);check(p.or(p1),arr);
   //check(p.negate(p1),arr);
  check(p.or(p1),arr);
 }
 public static void check(Predicate<Integer> p1,int arr[])
{
 for(int i=0;i<arr.length;i++)
 { 
   boolean p=p1.test(arr[i]);
   if(p)
    System.out.println(p);
  else
    System.out.println(p);
  }
}
}
  