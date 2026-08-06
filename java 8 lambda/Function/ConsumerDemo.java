import java.util.function.Consumer;
import java.util.List;
import java.util.Arrays;
class ConsumerDemo
{
 public static void main(String args[])
 {
  //Consumer<Integer> cc=no->System.out.println(no);
  //cc.accept(100);
  List<Integer> l1=Arrays.asList(10,4,5,20);
  //l1.forEach((no)-> System.out.println(no));
   l1.forEach(System.out::println);
}
}