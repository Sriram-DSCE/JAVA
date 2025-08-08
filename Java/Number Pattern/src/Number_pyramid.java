public class Number_pyramid {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            int ans=i;
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<i;j++){
                System.out.print(ans);
                --ans;
            }
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
