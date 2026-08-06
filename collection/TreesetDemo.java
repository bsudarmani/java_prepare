import java.util.TreeSet;
import java.util.LinkedList;
public class TreesetDemo {
    public static void main(String args[])
    {
        LinkedList ll=new LinkedList();
        ll.add(10);
        ll.add(45);
        ll.add(1);
        ll.add(99);
        ll.add(46);
        TreeSet ts=new TreeSet(ll);
        System.out.println(ts);
    }
}
