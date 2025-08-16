import java.io.*;
class Wcinvest
{
public static void main(String args[])
{
Float principal=new Float(0);
Float intrst= new Float(0);
int numyrs=0;
try
{
DataInputStream in=new DataInputStream(System.in);
System.out.print("Enter principal amount= ");
System.out.flush();
String principalString=in.readLine();
principal=Float.valueOf(principalString);
System.out.print("Enter interest rate= ");
System.out.flush();
String intrstString=in.readLine();
intrst=Float.valueOf(intrstString);
System.out.print("Enter number of years= ");
System.out.flush();
String numyrsString=in.readLine();
numyrs=Integer.parseInt(numyrsString);
}
catch(IOException e)
{
System.out.println("I/O Error");
System.exit(1);
}
float value=loan(principal.floatValue(),intrst.floatValue(),numyrs);
printline();
System.out.println("Final value=" + value);
printline();
}
static float loan(float p,float r,int n)
{
int yr=1;
float sum=p;
while(yr<=n)
{
sum=sum*(1+r);
yr=yr+1;
}
return sum;
}
static void printline()
{
for(int i=1;i<=30;i++)
{
System.out.print("=");
}
System.out.println(" ");
}
}