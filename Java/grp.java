import java.util.*;
public class grp
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        int gender=sc.nextInt();
        if(gender==1)
        {
            if(age>25)
            {
                System.out.println("group 1");
                
            }
            else if(age>25&&age<45)
            {
                System.out.println("group 3");
            }
        }
        else if(gender==2)
        {
            if(age>25)
            {
                System.out.println("group 2");
                
            }
            else if(age>25&&age<45)
            {
                System.out.println("group 4");
            }
            else if(age>=45)
            {
            System.out.println("Group 5");
            }
        }
        else{
            System.out.println("invalid");
        }
    }
}