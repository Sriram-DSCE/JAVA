import java.util.*;
public class check_prime {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int val[]=new int[n];
        for(int i=0;i<n;i++){
            val[i]=s.nextInt();
        }
        for(int i=0;i<n;i++){
            int flag=0;
            for(int j=1;j<=val[i];j++){
            if(val[i]%j==0){
                flag++;
               
            }
        
        }
        if(flag==2){
            System.out.println(val[i]);
        }
        }
    }
}
