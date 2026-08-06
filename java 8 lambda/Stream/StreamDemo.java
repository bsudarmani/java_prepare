import java.util.Arrays;
import java.util.stream.*;
import java.io.*;
import java.lang.*;
import java.util.OptionalInt;
class StreamDemo
{
public static void main(String args[])
{  
 //not work the code
 //int arr[]={10,20,30,40,50};
 //Arrays.stream(arr).sorted().forEach(no->System.out.println(no));

//Exception in thread "main" java.lang.IllegalStateException
 //int arr[]={45,23,59,56,70,43};
 //IntStream s=Arrays.stream(arr);
 //s=s.sorted();
//s.forEach(no->System.out.println(no));
//s.forEach(System.out::println);

int arr[]={65,35,39,49,90,65,90,39};

//Arrays.stream(arr).sorted().forEach(System.out::println);
 //OptionalDouble[55.6]

//System.out.println(Arrays.stream(arr).average());

//OptionalInt od=Arrays.stream(arr).min();max();

 //OptionalInt od=Arrays.stream(arr).findAny();findFirst()
//System.out.println(od.getAsInt());

//count the number
//long lg=Arrays.stream(arr).count();
//System.out.println(lg);

//distinct the number
//Arrays.stream(arr).distinct().forEach(elem->System.out.println(elem));

//filter the number
Arrays.stream(arr).filter(no->no%3==0).forEach(elem->System.out.println(elem));
}
}