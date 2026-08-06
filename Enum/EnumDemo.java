public class EnumDemo
{
  Day day;
  EnumDemo(Day day)
  {
    this.day=day;
  }
  public void disp()
  {
   switch(day)
   {
    case SUNDAY:
       System.out.println("sunday");
       break;
    case MONDAY:
      System.out.println("monday");
      break;
    case FRIDAY:
      System.out.println("friday");
      break;
    default:
      System.out.println("no day");
      break;
   }
  }

    public static void main(String args[])
    {
      EnumDemo ed=new EnumDemo(Day.MONDAY);
      ed.disp();

    }
}