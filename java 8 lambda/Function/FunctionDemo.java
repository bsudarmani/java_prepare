import java.util.function.Function;
class FunctionDemo 
{
 public static void main(String args[])
 {
  Function <String,Integer>  fu=name->name.length();
  System.out.println(fu.apply("anbukumar"));
 }
}