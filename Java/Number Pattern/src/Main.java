
public class Main {
    public static int perfectsquare(int num) {
        int s = 1;
        int e = num / 2;
        for (int i = 1; i <= e; i++) {
            int m = (s + e) / 2;
            if (m * m == num) {
                return 1;
            } else if (m * m < num) {
                s=m-1;
            } else if (m * m > num) {
                e=m+1;
            }
            }
        return 0;
        }
    public static void main(String[] args) {
        int num=9;
        int d=perfectsquare(num);
        System.out.println(d);
    }
}
