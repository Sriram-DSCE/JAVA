package Number_based;
import java.util.*;
public class Kaprekar_number {
    public static void main(String[] args) {
        int n=2000;
        int s1=n*n;
        int temp=s1;
        int c=0;
        while(s1>0) {
            s1/=10;
            c++;
        }
        int sum=0;
        for(int i=1;i<=c-1;i++) {
            int d=(int)Math.pow(10,i);
            if(d==n){            //10's,100's,1000's is not a kapreaker.So we can just skip it.
                continue;
            }
            sum=(int)(temp/d)+(temp%d);
            if(sum==n){
                break;
            }
        }
        if((int)sum==n){
            System.out.println("kapreaker");
        }
        else{
            System.out.println("not kapreaker");
        }
    }
}
