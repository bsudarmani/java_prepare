import java.util.HashMap;
public class Hashmapreal {
    public static void main(String args[])
    {
        String str="appaamma";
        HashMap<Character,Integer> hm=new HashMap<Character,Integer>();
        char[] c=str.toCharArray();
        for(char c1:c)
        {
           if(hm.containsKey(c1))
           {
            hm.put(c1,hm.get(c1)+1);
           }
           else
           {
            hm.put(c1,1);
           }
        }
        System.out.println(hm);
    }
}
