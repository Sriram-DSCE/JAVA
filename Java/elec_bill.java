import java.util.*;
public class elec_bill {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int m1=0,m2=0;
        for(int i=0;i<n;i++){
            if(m1<a[i]){
                m1=a[i];
            }
            if(m2<a[i]&&m1!=a[i]){
                if(m2==0)
                System.out.println(m1);
                else
                m2=a[i];
                System.out.println(m2);
            }
        }
        
    }
}
