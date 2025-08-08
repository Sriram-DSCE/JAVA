import java.util.*;
public class butterfly_ptrn {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n = sc.nextInt();
            for (int i = 1; i < n; i++) {
                int ans=i;
                for (int j = 1; j <= 2 * n - 1; j++) {
                    if (i+j>=2*n) {
                        System.out.print(ans);
                        ans--;
                    }
                    else if(j<=i){
                        System.out.print(j);
                    }
                    else{
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            for (int i = n; i >= 1; i--) {
                int ans=i;
                for (int j = 1; j <= 2 * n - 1; j++) {
                    if (i+j>=2*n) {
                        System.out.print(ans);
                        --ans;
                    }
                    else if(j<=i){
                        System.out.print(j);
                    }
                    else{
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }
