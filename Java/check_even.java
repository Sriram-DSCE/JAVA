import java.util.*;
public class check_even {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int val[]=new int[n];
        for(int i=0;i<n;i++){
        val[i]=s.nextInt();
    }
    int count=0;
    for(int i=0;i<n;i++){
        if(val[i]%2==0){
            count++;
        }
    }
    System.out.println(count);
    }
}
