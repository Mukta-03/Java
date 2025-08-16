class Elseifladd
{
public static void main(String args[])
{
int rollno[]={1201,1202,1203,1204,1205,1206,1207,1208,1209,1210};
int marks[]={79,84,96,45,30,24,66,93,71,59};
System.out.println("Roll numbers with their marks-");
System.out.println("Roll no."+ " Marks");
for(int i=0; i<rollno.length;i++)
{
System.out.print(rollno[i]);
System.out.println("      "+marks[i]);
}
System.out.println("\nResult-\n");
for(int i=0; i<rollno.length;i++)
{
if(marks[i]>80)
System.out.println(rollno[i] +" Ist Division");
else if(marks[i]>60)
System.out.println(rollno[i] +" IInd Division");
else if(marks[i]>40)
System.out.println(rollno[i] +" IIIrd Division");
else
System.out.println(rollno[i] +" Fail");
}
}
}