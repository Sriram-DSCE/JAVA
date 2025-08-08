package Methods;

public class subarray {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int n=a.length;
        for(int s=0;s<n;s++){
            for(int e=0;e<n;e++){
                for(int i=s;i<=e;i++){
                    System.out.print(a[i]);
                }
                System.out.println();
            }
        }
    }
}
