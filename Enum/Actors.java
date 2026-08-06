public enum Actors {
    VIJAY(40),AJITH(70),SK(27),KAMAL(67),SUDAR,SANJEEVI;
    public  int salary;
    Actors(int salary)
    {
     this.salary=salary;
    }
   Actors()
   {
    this.salary=0;
   }
   public int getSalary()
   {
    return this.salary;
   }
    public static void main(String args[])
    {
        System.out.println("enum method");
       
    }
}
