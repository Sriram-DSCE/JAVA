public class inner_reducing {
        public static void main(String[] args) {
            int n=4;
            for(int i=0;i<=2*n;i++){
                for(int j=0;j<=2*n;j++){
                    int ans=n-Math.min(Math.min(i,2*n-i),Math.min(j,2*n-j));
                    System.out.print(ans);
                }
                System.out.println();
            }
        }
    }

