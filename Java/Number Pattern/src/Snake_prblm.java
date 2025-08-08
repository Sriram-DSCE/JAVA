public class Snake_prblm {
    public static void main(String[] args) {
        int n=4;
        for (int i = 1; i <= 2*n+1; i++) {
            if((i%2)==1){
                for(int j=1;j<=2*n;j++){
                    System.out.print(i);
                }
                System.out.println(i+1);
            }
            else{
                System.out.print(i+1);
                for(int j=1;j<=2*n;j++){
                    System.out.print(i);
                }
                System.out.println();
            }
        }
    }
}
