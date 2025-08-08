import java.util.*;
public class prft_num {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=0;
        for(int i=1;i<n;i++)
        {
            if(n%i==0)
            {
                num=num+i;
            }
        }
        if(n==num)
        {
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}
