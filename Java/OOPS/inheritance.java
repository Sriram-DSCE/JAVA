import java.util.*;
class Main
{
    Scanner s=new Scanner(System.in);
    int a;
    void check()
    {
      a=s.nextInt();
    }
}
public class inheritance extends Main
{
    void chk()
    {
        check();
        if(a<0)
        {
        System.out.println("Negative");
    }
    else if(a>0){
        System.out.println("Positve");
    }
    else
    {
        System.out.println("Neutral");
}
}
	public static void main(String[] args)
	{
        inheritance obj=new inheritance();
		obj.chk();
		
	}
}