package Number_based;

public class Armstrong_number {
    public static void main(String[] args) {
        int n = 370;
        int temp = n;
        int c = 0;
        while (n > 0) {
            int rem = n % 10;
            c++;
            n = n / 10;
        }
        n = temp;
        int sum = 0;
        while (n > 0) {
            int rem = n % 10;
                sum=sum+(int)Math.pow(rem,c);
            n/=10;
        }
        if(sum==temp){
            System.out.println("Armstrong number");
        }
        else {
            System.out.println("Not an Armstrong number");
        }
    }
}
