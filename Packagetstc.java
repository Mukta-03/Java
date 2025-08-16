import pack2.ClassB;
class ClassC extends ClassB
{
int b=789;
void displayC()
{
System.out.println("Class C");
System.out.println("a="+ a);
System.out.println("b="+ b);
}
}
class Packagetstc
{
public static void main(String args[])
{
ClassC objC=new ClassC();
objC.displayB();
objC.displayC();
}
}