package getset;

public class GetterDemo {
 private int price=1000;
 public int getPrice()
 {
  return this.price;
 }
 public int setPrice(int value)
 {
   if(value>1000)
   {
    this.price=value;
   }
 return price; 
 }
}
