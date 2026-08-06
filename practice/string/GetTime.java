import java.io.*;
import java.util.*;
class GetTime
{
 public static void main(String args[])
 {
   Calendar c=Calendar.getInstance();
  System.out.println("System current time");
  System.out.format("%td %tm %ty",c,c,c);
  System.out.println("------------------");
  System.out.format("%th %tm sec:%ts %tp",c,c,c,c);  
 }
}