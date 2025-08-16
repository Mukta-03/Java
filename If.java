class If
{
public static void main(String args[])
{
int i,c=0,cT=0,cO=0;
float[] weight={46.0F,55.0F,48.0F,57.0F,67.0F};
float[] height={176.2F,175.3F,172.7F,171.3F,168.9F};
for(i=0;i<=4;i++)
{
if(weight[i]<50.0 && height[i]>170.0)
{
c=c+1;
}
cT=cT+1;
}
cO=cT-c;
System.out.println("Number of persons with weight<50 and height>170="+c);
System.out.println("Others="+cO);
}
}