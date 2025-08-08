import java.util.*;
public class mark {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int ma=sc.nextInt();
        int ph=sc.nextInt();
        int ch=sc.nextInt();
        if(ma>=65&&ph>=55&&ch>=50)
        {
            System.out.println("Congrats.You are eligible");
        }
        else{
            System.out.println("Sorry.You are eligible");
        }
    }
}
