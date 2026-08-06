public class ActorDemo {
    Actors actors;
     
//     ActorDemo(Actors actors)
//     {
//         this.actors=actors;
//     }
//   public void act()
//   {
//    switch(actors)
//    {
//     case SK:
//      System.out.println("sivakarthikeyan");
//      break;
//      case AJITH:
//      System.out.println("ajith");
//      break;
//      case VIJAY:
//      System.out.println("vijay");
//      break;
//      case KAMAL:
//      System.out.println("kamal");
//      break;
//    }
//   }
 public static void main(String args[])
 {
//    ActorDemo ad=new ActorDemo(Actors.AJITH);
//    ad.act();
       Actors ac[]=Actors.values();
       for(int i=0;i<ac.length;i++)
       {
        System.out.println(ac[i] + " " + ac[i].getSalary());
       }
 }   
}
