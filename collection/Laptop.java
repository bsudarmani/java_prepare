public class Laptop {
    int price,gb;
    boolean desc;
public Laptop(int price,int gb,boolean desc)
 {
    this.price=price;
    this.gb=gb;
    this.desc=desc;
 }   
public String toString()
{
    return " " + this.price + "  "  + this.gb +"   "+ this.desc ;
}

}
