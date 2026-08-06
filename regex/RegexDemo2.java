import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.StringTokenizer;
class RegexDemo2
{
 public static void main(String args[])
 {
  //StringTokeizer
  //type1
  //StringTokenizer st=new StringTokenizer("www.google.com");
  //System.out.println(st.countTokens());
  //type2
  //StringTokenizer st=new StringTokenizer("www.google.com",".");
  //type3
  //StringTokenizer st=new StringTokenizer("https://www.google.com/anjac",":",true);
 // while(st.hasMoreTokens())
 //{
  //System.out.println(st.nextToken());
 //}
 String names="https://www.google.com/anjac";
 String str[]=names.split("\\\\|\\.|\\/|\\:");
 for(String str1:str)
  System.out.println(str1);

 }
}