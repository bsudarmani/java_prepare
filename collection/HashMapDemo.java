import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
public class HashMapDemo
{
    public static void main(String args[])
    {
        HashMap<Integer,String> hs=new HashMap<Integer,String>();
        hs.put(1,"sudar");
        hs.put(2,"mani");
        hs.put(3,"venu");
        hs.put(4,"priya");
        hs.put(5,"priya");
        System.out.println(hs);
        //keyset
        Set s=hs.keySet();
        System.out.println(s);
        Collection c=hs.values();
        System.out.println(c);
        Set es=hs.entrySet();
        System.out.println(es);
        Iterator i=es.iterator();
        while(i.hasNext())
        {
         Map.Entry me=(Map.Entry)i.next();
        //  System.out.println(me.getKey());
        //  System.out.println(me.getValue());
        if(me.getValue().equals("venu"))
        {
            me.setValue("banu");
        }
         System.out.println(me.getValue());
         
        }
    }
}