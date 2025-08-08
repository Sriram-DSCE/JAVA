package Number_based;

public class Strong_number {
    public static void main(String[] args) {
        int n=145;
        int temp=n;
        int sum=0;
        while(n!=0){
            int rem=n%10;
            int fact=1;
            for(int i=rem;i>=2;i--){
                fact*=i;
            }
            sum+=fact;
            n=n/10;
        }
        n=temp;
        if(sum==n){
            System.out.println("strong number");
        }
        else {
            System.out.println("not strong number");
        }
    }
}
