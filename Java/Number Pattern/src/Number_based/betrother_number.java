package Number_based;

public class betrother_number {
    public static void main(String[] args) {
        int n=48;
        int m=75;
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        int d=0;
        for(int j=1;j<m;j++){
            if(m%j==0){
                d=d+j;
            }
        }
        if(n+1==d && m+1==sum){
            System.out.println("betrother_number");
        }
        else {
            System.out.println("not an betrother_number");
        }
    }
}
