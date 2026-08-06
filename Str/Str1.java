class Str1
{
    public static void main(String args[])
    {
     //string method
     String s1=new String("hii java");
     String s2=new String("Hii php");
    //System.out.print(s1);
   //System.out.println(s1.length());
   //System.out.println(s1.isEmpty());

  //string comparsion method
   /*boolean result=s1.equalsIgnoreCase(s2);
   System.out.println(result);
   if(s1.length()==s2.length())
    {
     System.out.println("==");
    }
     if(s1.equalsIgnoreCase(s2))
      System.out.println("equals");
   int n1=s1.compareTo(s2);
   int n2=s2.compareTo(s1);
   System.out.println(n1);
   System.out.println(n2);*/
   boolean result=s1.startsWith("hii");
   boolean result1=s2.endsWith("php");
  System.out.println(result);
  System.out.println(result1);
  System.out.println(s1.startsWith("java",4));
  //System.out.println(s2.endsWith("php",4));
   }
}