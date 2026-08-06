import java.io.*;
import java.util.*;
import java.time.Period;
import java.time.LocalDate;
import java.time.*;
class AGe1
{
 public static void main(String args[])throws IOException
 {
  DataInputStream dis=new DataInputStream(System.in);
  int num=Integer.parseInt(dis.readLine());
  int num1=Integer.parseInt(dis.readLine());
  int num2=Integer.parseInt(dis.readLine());
  LocalDate ob=LocalDate.of(num,num1,num2);
  cal(ob);
 }
static int cal(LocalDate ob1)
 {
LocalDate current=LocalDate.now();
Period period=Period.between(ob1,current);
System.out.println(period.getYears()+period.getMonths()+period.getDays());
}