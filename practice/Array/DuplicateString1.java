import java.util.Arrays;
import java.util.HashSet;
class DuplicateString1
{
 public static void main(String args[])
 {
  String str1[]={"caption","miller","leo","ayalaan","leo"};
  HashSet set=new HashSet();
  for(int i=0;i<str1.length;i++)
  {
   for(int j=i+1;j<str1.length;j++)
   {
    if(str1[i].equals(str1[j]))
       set.add(str1[i]);
   }
  }
 System.out.println(set);
 }
}