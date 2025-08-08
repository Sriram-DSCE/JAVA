public class reverse_string {
    public static void main(String[] args) {
        String s="aeioucd";
        char[] a=s.toCharArray();
        char t;
        int i=0;
        int j=s.length()-1;
        while(i<j) {
            t=a[i];
            a[i]=a[j];
            a[j]=t;
            i++;
            j--;

        }
        System.out.println(s);
    }
}
