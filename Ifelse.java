class Ifelse
{
public static void main(String args[])
{
int number[]={23,45,66,44,3,87,6,4,201,58,39};
int i,even=0,odd=0;
for(i=0;i<number.length;i++)
{
if((number[i]%2)==0)
{
even=even+1;
}
else
{
odd=odd+1;
}
}
System.out.println("Even numbers="+even +" and " +"Odd numbers="+odd);
}
}