class Student
{
int rollno;
void getno(int n)
{
rollno=n;
}
void putno()
{
System.out.println("Roll No. :"+ rollno);
}
}
class Test extends Student
{
float part1,part2;
void getmarks(float m1,float m2)
{
part1=m1;
part2=m2;
}
void putmarks()
{
System.out.println("marks obtained");
System.out.println("Part 1="+ part1);
System.out.println("Part 2="+ part2);
}
}
interface Sports
{
float sportswt=5.0f;
void putwt();
}
class Results extends Test implements Sports
{
float total;
public void putwt()
{
System.out.println("Sports wt="+ sportswt);
}
void display()
{
total=part1 + part2 + sportswt;
putno();
putmarks();
putwt();
System.out.println("Total score="+ total);
}
}
class Multinhrt
{
public static void main(String args[])
{
Results student1=new Results();
student1.getno(1111);
student1.getmarks(44.2f,34.3f);
student1.display();
}
}
