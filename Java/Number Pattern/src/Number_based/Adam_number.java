package Number_based;

public class Adam_number {
        public static void main(String[] args) {
            int n=12;
            int rev=0;
            int rem;
            int s1=n*n;
            while(n!=0){
                rem=n%10;
                rev=rev*10+rem;
                n/=10;
            }
            int s2=rev*rev;
            int d=0;
            while(s2!=0){
                rem=s2%10;
                d=d*10+rem;
                s2/=10;
            }
            if(s1==d){
                System.out.println("adam");
            }
            else{
                System.out.println("not");
            }
        }
    }

