public class pseudo_code1 {
    public static int work(int e,int f){
        if(e<f)
        return work(f,e);
        else if(f!=0)
        return e + work(e,f-1);
        else
        return 0;
    }
    public static void main(String args[]){
        int e=7,f=8;
        System.out.println("Output: "+ work(e,f));
    }
}
