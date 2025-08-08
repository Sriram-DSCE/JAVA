// ...existing code...
public class Main {
    public static void main(String args[]){
        int n=5;
        for(int i=1;i<n;i++){
            for(int j=1;j<=2*n-1;j++){
                if(j<=i||i+j>=2*n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            
        }
        for(int i=n;i>=1;i--){
            for(int j=1;j<=2*n-1;j++){
                if(j<=i||i+j>=2*n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            
        }
    }
}
