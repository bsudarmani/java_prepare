import java.io.*;
import java.util.*;
import java.lang.*;
class Instance
{ 

final void  speed()
{
final int speed=200;
}
void speed()
{
int speed=400;
}
Instance()
{
int speed=1000;
}
void disp()
{
System.out.println("speed" + " " + speed);
}
public static void main(String args[])
{
 Instance i=new Instance();
i.speed();
}
}



