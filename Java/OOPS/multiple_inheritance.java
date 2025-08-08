interface addition
{
    int add(int a,int b);
}
interface subraction
{
    int sub(int a,int b);
}
public class multiple_inheritance implements addition,subraction
{
public int add(int a,int b)
{
    return a+b;
}
public int sub(int a,int b)
{
    return a-b;
}
public static void main(String[] args) 
{
    multiple_inheritance obj=new multiple_inheritance();
    int num1=10;
    int num2=20;
    System.out.println("Addition: "+ obj.add(num1,num2));
    System.out.println("Subraction: "+ obj.sub(num1,num2));
}
}
