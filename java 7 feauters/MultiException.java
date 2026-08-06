import java.lang.*;
import java.io.*;
import java.util.*;
class MultiException
{
 public static void main(String args[])
 {
  try{
   int a[]=new int[10];
   a[10]=9/0;
}
catch(ArrayIndexOutOfBoundsException | ArithmeticException e)
{
 System.out.println("exception");
}

}
}