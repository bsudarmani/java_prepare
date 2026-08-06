import java.util.regex.Pattern;
import java.util.regex.Matcher;
class RegexDemo1
{
 public static void main(String args[])
 {
  String names="Tamil is old language";
  //String str[]=names.split("a");
  //for(String s:str)
  //System.out.println(s);

 //Patten using split method

 Pattern p=Pattern.compile("a");
 String str2[]=p.split(names);
 for(String str:str2)
 System.out.println(str);
 }
}