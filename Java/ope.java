import java .util.*;
public class ope {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        char ope=sc.next().charAt(0);
        switch(ope)
        {
            case '+':
            {
                System.out.println(num1+num2);
                break;
            }
            case '-':
            {
                System.out.println(num1-num2);
                break;
            }
            case '*':
            {
                System.out.println(num1*num2);
                break;
            }
            case '/':
            {
                if(num2>0){
                System.out.println(num1/num2);
                }
                else{
                    System.out.println("cannot divide 0");
                }
                break;
            }
            case '%':
            {
                System.out.println(num1%num2);
                break;
            }
            default:{
                System.out.println("invalid");
            }
        }
    }
}
