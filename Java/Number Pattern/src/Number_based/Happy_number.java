package Number_based;

public class Happy_number {
    public static void main(String[] args) {
        int n=19;
        while(n!=1 && n!=4){
            int sum=0;
            while(n>0){
                int rem=n%10;
                sum=sum+(rem*rem);
                n/=10;
            }
            n=sum;
        }
        if(n==1){
            System.out.println("Happy number");
        }
        else{
            System.out.println("Not happy number");
        }
    }
}
