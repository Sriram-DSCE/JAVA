import java.util.*;
class Main
{
    Scanner s=new Scanner(System.in);
    int a,b,c;
    void sum(){
        System.out.println("value of a: ");
    a=s.nextInt();
    System.out.println("value of b: ");
    b=s.nextInt();
    }
}
class addition extends Main
{
    void add(){
        sum();
        int c=a+b;
        System.out.println(c);
    }
}
class subraction extends addition
{
    void sub(){
        add();
        sum();
        int c=a-b;
        System.out.println(c);
    }
}
class multiplication extends subraction
{
    void mul()
    {
        sub();
        sum();
        int c=a*b;
        System.out.println(c);
    }
}
class division extends multiplication
{
    void div()
    {
        mul();
        sum();
        int c=a/b;
        System.out.println(c);
    }


public static void main(String args[]){
    division obj=new division();
    //obj.sub();
    //obj.add();
    //obj.mul();
    obj.div();
}
}