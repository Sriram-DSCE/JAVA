package Number_based;

public class binary2decimal {
    public static void main(String[] args) {
        int n=10001;
        int i=0;
        int sum=0;
        while (n > 0) {
            int rem=n%10;
            if(rem==1){
                sum=sum+(int)Math.pow(2,i);
            }
            i++;
            n=n/10;
        }
        System.out.println(sum);
    }
}
