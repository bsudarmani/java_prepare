import java.io.*;
import java.util.*;
import java.time.Period;
import java.time.LocalDate;
class Age
{
 public static void main(String args[])throws IOException
  {
   DataInputStream dis=new DataInputStream(System.in);
   String Str=dis.readLine();
   LocalDate ob=LocalDate.parse(Str);
   System.out.println("your age " + cal(ob));
}
static int cal(LocalDate ob)
{
LocalDate current=LocalDate.now();
if((ob!=null)&&(current!=null))
{
return Period.between(ob,current).getYears();
}
else
{
return 0;
}
}
}