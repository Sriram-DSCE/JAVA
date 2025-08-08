package Number_based;

public class while_loop {
    public static void main(String[] args) {
        byte i=1;
        byte count=0;
        while(true){
            if(i==0)
                break;
            //System.out.println("hi");
            count+=1;
            i++;
        }
        System.out.println(count);
    }
}
