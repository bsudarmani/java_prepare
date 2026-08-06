import java.io.*;
import java.util.*;
import java.time.Period;
import java.time.LocalDate;
import java.time.*;
class Agecal
{
 public static void main(String args[])throws IOException
 {
  DataInputStream dis=new DataInputStream(System.in);
  String Str;
  Str=dis.readLine();
  int num1=Integer.parseInt(Str);
  Str=dis.readLine();
  int num2=Integer.parseInt(Str);
  Str=dis.readLine();
  int num3=Integer.parseInt(Str);
  LocalDate ob=LocalDate.of(num1,num2,num3);
  cal(ob);
 }
static int cal(LocalDate ob1)
 {
LocalDate current=LocalDate.now();
Period period=Period.between(ob1,current);
return(period.getYears()+period.getMonths()+period.getDays());
}
}