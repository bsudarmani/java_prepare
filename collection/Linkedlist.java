import java.util.LinkedList;
public class Linkedlist {
    public static void main(String args[])
    {
        LinkedList ll=new LinkedList();
        ll.add(10);
        ll.add("s");
        ll.add("mani");
        // System.out.print(ll);
        ll.remove(1);
        ll.contains("s");
        ll.addFirst("abc");
        ll.addLast("end");
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
        //poll remove the first value
        ll.poll();
        //offer insert the value in last place
        ll.offer("sudha");
        ll.offerFirst("kavi");
        ll.offerLast("priya");
        ll.clear();
        // System.out.println(ll.hashCode());
        System.out.println(ll);
        LinkedList  l2=new LinkedList();
        l2.addAll(ll);
        l2.add("sudar");
        l2.add(2);
        l2.add(3);
        l2.add(25);
        l2.add(null);
        System.out.println(l2);

    }
}
