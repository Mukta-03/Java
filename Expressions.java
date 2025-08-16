class Expressions
{
public static void main(String args[])
{
//Declaration and initialization
int a=15,b=10,c=8,d=4;
float m=8.2F,n=5.1F;

//Order of evaluation
int ans1=a*b+c/d;
int ans2=a*(b+c)/d;

//Type conversion
float ans3=a/c;
float ans4=(float)a/c;
float ans5=a/n;

//Modulo operations
int ans6=a%c;
float ans7=m%n;

//Logic operations
boolean b1=a>b && c>d;
boolean b2=a<b && c>d;
boolean b3=a<b || c>d;
boolean b4=!(a-b==c);

System.out.println("a="+a +", b="+b +", c="+c +", d="+d +", m="+m +", n="+n);
System.out.println("Order of evaluation");
System.out.println("a*b+c/d="+ans1);
System.out.println("a*(b+c)/d="+ans2);

System.out.println("Type conversion");
System.out.println("a/c="+ans3);
System.out.println("(float)a/c="+ans4);
System.out.println("a/n="+ans5);

System.out.println("Modulo operations");
System.out.println("a%c="+ans6);
System.out.println("m%n="+ans7);

System.out.println("Logic operations");
System.out.println("a>b && c>d="+b1);
System.out.println("a<b && c>d="+b2);
System.out.println("a<b || c>d="+b3);
System.out.println("!(a-b==c)="+b4);
}
}





