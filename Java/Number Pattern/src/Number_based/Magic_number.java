package Number_based;

public class Magic_number {
    public static void main(String[] args) {
        int n=1729;//172 17 1
        int temp=n;
        int sum=0;//9 11 18
        while(n>0){
            int Last_digit=n%10;//9 2 7
            sum=sum+Last_digit;//9 11 18
            n=n/10;//172 17 1
        }
        n=temp;
        int m=sum;
        int rev=0;
        while(sum>0){
            int rem=sum%10;
            rev=rev*10+rem;
            sum=sum/10;
        }
        int s1=rev*m;
        if(s1==temp){
            System.out.println("magic number");
        }
        else{
            System.out.println("not magic number");
        }
    }
}
