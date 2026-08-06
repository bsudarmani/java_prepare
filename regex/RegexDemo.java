import java.util.regex.Pattern;
import java.util.regex.Matcher;
class RegexDemo
{
 public static void main(String args[])
 {
  String Sentence="sudar how are you sudar12345@gmail.com";
  //character classes ^  $  |  group() start() end()
  //character classes [su] [^su] [^su1234@] [^a-zA-Z0-9]
  //predefined(Meta) classes \\s \\S \\d \\D 
  // \\b \\B  \\G
  //special character .  \\.
  //Qualifiers + * ? {}
  Pattern p=Pattern.compile("suda?");
  Matcher m=p.matcher(Sentence);
  int count=0;
  while(m.find())
  {
  count++;
  System.out.println("regex: "+m.group() + " start :" + m.start() + "end :" +m.end());
  }
  System.out.println("count the word : "+ count);
 }
}