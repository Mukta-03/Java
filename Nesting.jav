class Nesting
{
public static void main(String args[])
{
int a=579,b=430,c=-300;
System.out.print("Largest no. is ");
if(a>b)
{
if(a>c)
{
System.out.print(a);
}
else
{
System.out.print(c);
}
}
else
{
if(c>b)
{
System.out.print(c);
}
else
{
System.out.print(b);
}
}
}
}