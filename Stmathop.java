class Stmathop
{
static float mul(float m,float n)
{
return m*n;
}
static float div(float m,float n)
{
return m/n;
}
}
class Stmathapp
{
public static void main(String args[])
{
float a=Stmathop.mul(3.0f,6.0f);
float b=Stmathop.div(a,2.0f);
System.out.println(" b = "+ b);
}
}