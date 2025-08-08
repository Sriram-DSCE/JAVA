import java.util.*;
public class hrshd_num {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=n;
        int sum=0;
        while(n>0)
        {
            int d=n%10;
            sum=sum+d;
            n/=10;
            
        }
        if(x%sum==0)
        {
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}
