import java.util.Arrays;
class ArraysDemo 
{
    public static void main(String args[])
    {
    //sort()
     int s1[]={109,45,38,78,55,46};
     Arrays.sort(s1);
     System.out.println("sorted number");
     for(int s:s1)
     System.out.println(s);
     //binary search
     int a1[]={78,39,48,90,57};
    //  int key=48;
     int a=Arrays.binarySearch(a1,48);
     System.out.println("find the number"+a);
     int si=1;
     int ei=4;
     int key=10;
     int a2=Arrays.binarySearch(a1,si,ei,key);   //last index not accepted
     System.out.println("find the number"+a2);  //-4 error sorted array present the place in value
     System.out.println(Arrays.binarySearch(a1,10));
     System.out.println(Arrays.binarySearch(a1,60));
     System.out.println(Arrays.binarySearch(a1,1,3,45));
     System.out.println(Arrays.binarySearch(a1, 1, 3, 34));
     //equals()
     boolean text=a1.equals(s1);
    System.out.println("equals:"+text);
    //toString()
    System.out.println("tostring"+Arrays.toString(s1));
    //hashcode
    System.out.println("a1 hashcode"+a1.hashCode());
    System.out.println("a2 hashcode"+s1.hashCode());
    //fill
   int c3[]={45,56,8,79,90};
   Arrays.fill(c3,4);
   for(int c2:c3)
   {
    System.out.println("fill"+c2);
   }
   Arrays.fill(c3,1,3,50);
   for(int c4:c3)
   {
    System.out.println("fill"+c4);
   }
   System.out.println(Arrays.toString(c3));
   Arrays.fill(c3,1,3,9);
   System.out.println(Arrays.toString(c3));
    }
}

