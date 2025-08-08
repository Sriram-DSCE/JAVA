package Number_based;

public class reverse_number {
    public static void main(String[] args) {
        int n=-765;
        int a=0;
        if(n<0){
            n=n*(-1);
        }
        while(n!=0){
            int rem=n%10;
            a=a*10+rem;
            n/=10;
        }
        System.out.println(a);
    }
}


