class Room
{
int l,b;
Room(int x,int y)
{
l=x;
b=y;
}
int area()
{
return (l*b);
}
}
class Bedroom extends Room
{
int h;
Bedroom(int x, int y, int z)
{
super(x,y);
h=z;
}
int vol()
{
return(l*b*h);
}
}
class Singleinhrt
{
public static void main(String args[])
{
Bedroom room1=new Bedroom(20,25,28);
int area1=room1.area();
int vol1=room1.vol();
System.out.println("Area="+ area1);
System.out.println("Volume="+ vol1);
}
}
