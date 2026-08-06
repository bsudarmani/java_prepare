import java.util.ArrayList;
import java.lang.*;
import java.util.*;
import java.io.*;
class StreamDemo1
{
public static void main(String args[])
{
 ArrayList al=new ArrayList();
 al.add(10);
 al.add(100);
//count the element
//System.out.println(al.stream().count());

//distinct the element
//al.stream().distinct().forEach(no->System.out.println(no));

//sorted the element
//al.stream().distinct().sorted().forEach(no->System.out.println(no));

//comparator interface2
//al.stream().sorted((elem1,elem2)->+123).forEach(System.out::println);

//map and filter
// al.stream().filter(no->no) .forEach(System.out::println);

//limit //skip 
// al.stream().limit(4).skip(1).forEach(System.out::println);

//reduce
// Optional op=al.stream().reduce( (no1,no2)->no1+no2);
// System.out.print(op.get());

//converting Arraylist to array
// Object ob[]=al.stream().toArray();
// for(Object obj:ob)
// System.out.println(obj);

//parallel Stream  and forEachordered(elem1->System.out.println(elem1));
// al.parallelStream().forEachOrdered(elem1->System.out.println(elem1));

//parallel
al.stream().parallel().forEachOrdered(System.out::println);
}
}