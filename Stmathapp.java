class Mathop
{
static float mul(float m,float n)
{
returnz m*n;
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
float a=Mathop.mul(3.0f,6.0f);
float b=Mathop.div(a,2.0f);
System.out.println(" b = "+ b);
}
}