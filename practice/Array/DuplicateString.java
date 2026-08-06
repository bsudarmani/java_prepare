import java.util.Arrays;
import java.lang.*;
import java.util.HashSet;
class DuplicateString
{
 public static void main(String args[])
 {
  String str1[]={"siththa","miller","leo","jawan"};
  String str2[]={"ayalaan","leo","joe","caption"};
  HashSet set=new  HashSet();
  for(int i=0;i<str1.length;i++)
  {
   for(int j=0;j<str2.length;j++)
    {
     if(str1[i].equals(str2[j]))
      set.add(str2[j]);
    }
  }
 System.out.println(set);
 }
}
