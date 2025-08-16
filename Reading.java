import java.io.DataInputStream;
class Reading
{
public static void main(String args[])
{
DataInputStream in=new DataInputStream(System.in);
int a=0;
float b=0.0f;
try
{
System.out.println("Enter an integer=");
a=Integer.parseInt(in.readLine());
System.out.println("Enter a float number=");
b=Float.valueOf(in.readLine()).floatValue();
}
catch(Exception e){}
System.out.println("Intnumber="+a);
System.out.println("Floatnumber="+b);
}
}