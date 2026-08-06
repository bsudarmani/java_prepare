import java.util.*;
import java.io.*;

class StringDemo {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the String:");
    String str = sc.next();
    System.out.println("choose the option [1-5] string");
    System.out.println("choose the option [6-9] stringbuffer ");
    System.out.println("choose the option [10-13] stringbuilder ");
    int choose = sc.nextInt();
    switch (choose) {
      case 1:
        char ch = str.charAt(1);
        System.out.println(ch);
        break;
      case 2:
        System.out.println("Enter your string & compare");
        String str2 = sc.next();
        System.out.println(str2.compareTo(str));
        break;
      case 3:
        System.out.println("enter your string & equals");
        String str3 = sc.next();
        System.out.println(str3.equals(str));
        break;
      case 4:
        System.out.println("Contains the string");
        String str4 = sc.next();
        System.out.println(str.contains(str4));
        break;
      case 5:
        System.out.println("lower and Upper");
        String str6 = str.toLowerCase();
        String str7 = str.toUpperCase();
        System.out.println(str6 + " " + str7);
        break;
      case 6:
        System.out.println("append the string");
        StringBuffer stb = new StringBuffer(str);
        stb.append(str);
        System.out.println(stb);
        break;

      case 7:
        System.out.println("insert the string");
        StringBuffer stb2 = new StringBuffer(str);
        stb2.insert(1, str);
        System.out.println(stb2);
        break;

      case 8:
        System.out.println("replace the string");
        StringBuffer sb3 = new StringBuffer(str);
        sb3.replace(1, 3, str);
        System.out.println(sb3);
        break;

      case 9:
        System.out.println("delete the string");
        StringBuffer sb4 = new StringBuffer(str);
        sb4.delete(1, 3);
        System.out.println(sb4);
        break;

      case 10:
        System.out.println("reverse the string");
        StringBuilder sbu1 = new StringBuilder(str);
        sbu1.reverse();
        System.out.println(sbu1);
        break;

      case 11:
        System.out.println("length the string");
        StringBuilder sbu2 = new StringBuilder(str);
        System.out.println(sbu2.length());
        break;

      case 12:
        System.out.println("capcity of string");
        StringBuilder sbu3 = new StringBuilder(str);
        System.out.println(sbu3.capacity());
        break;
     default:
       System.out.println("not select any string operation");
    }

  }
}