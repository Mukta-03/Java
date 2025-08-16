class  Typecasting
{
public static void main(String args[])
{
System.out.println("Variables created");
char c='y';
byte b=10;
short s=1775;
int i=234566789;
long l=23468357L;
float f=45.3F;
double d=0.0000003546;
System.out.println("c ="+c);
System.out.println("b ="+b);
System.out.println("s ="+s);
System.out.println("i ="+i);
System.out.println("l ="+l);
System.out.println("f ="+f);
System.out.println("d ="+d);
System.out.println("Types converted");
short s1=(short)b;
short s2=(short)i;
float n1=(float)l;
int m1=(int)f;
System.out.println("(short)b ="+s1);
System.out.println("(short)i ="+s2);
System.out.println("(float)l ="+n1);
System.out.println("(int)f ="+m1);
}
}

