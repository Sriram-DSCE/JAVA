package Methods;

public class search_rotatedarray {
    public static int searcharray(int[] a, int t) {
        int s=0;
        int e=a.length-1;
        while(s<=e){
            int m=(s+e)/2;
            if(a[m]==t){
                return  m;
            }
            else if(a[s]<a[m]){
                if(t>a[s] && t<a[m]){
                    e=m-1;
                }
                else{
                    s=m+1;
                }
            }
            else{
                if(t>a[s] && t>a[m]){
                    e=m-1;
                }
                else {
                    s=m+1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
            int[] a={4,5,6,7,0,1,2};
            int t=0;
            int d=searcharray(a,t);
        System.out.println(d);
    }
}
