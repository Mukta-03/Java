class Room
{
float length;
float breadth;
void getdata(float a,float b)
{
length=a;
breadth=b;
}
}
class RoomArea
{
public static void main(String args[])
{
float area;
Room Room1=new Room();
Room1.getdata(13,11);
area=Room1.length*Room1.breadth;
System.out.println("Area of the Room="+area);
}
}