// import java.util.Comparator;
// public class ComparatorDemo implements Comparator
// {
//     public int compare(Object o1,Object o2)
//     {
//         String str1=(String)o1;
//         String str2=(String)o2;
//         int result=str1.compareTo(str2);
//         if(result>0)
//             return -1;
//         else if(result <0)
//            return 01;
//         else
//            return 0;
//     } 
// }
import java.util.Comparator;
public class ComparatorDemo implements Comparator
{
    public int compare(Object ob1,Object ob2)
    {
        String str1=(String)ob1;
        String str2=(String)ob2;
        System.out.println("str1"+str1);
        System.out.println("str2"+str2);
        int result=str1.compareTo(str2);
        if(result>0)
         return -1;
        else if(result<0)
         return 1;
        else
         return 0;      
    }
}
