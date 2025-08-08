package Methods;
import java.util.*;
public class Binary_search {
    public static int missing(int[] a, int t){
        Arrays.sort(a);
        int s=0;
        int e=a.length-1;
        while(s<=e){
            int m=(s+e)/2;
            if(a[m]==t){
                return m;
        }
            else if(t>a[m]){
                s=m+1;
            }
            else{
                e=m-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] a={4,2,5,6,3,7,8,9};
        int t=3;
        int d=missing(a,t);
        System.out.println(d);
    }
}
