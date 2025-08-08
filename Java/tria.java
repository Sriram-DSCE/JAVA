import java.util.*;
public class tria {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int shp1=sc.nextInt();
        int shp2=sc.nextInt();
        int shp3=sc.nextInt();
        if(shp1==shp2&&shp2==shp3&&shp1==shp3)
        {
            System.out.println("Equilateral");
        }
        else if(shp1==shp2||shp2==shp3||shp1==shp3)
        {
            System.out.println("Isosceles");
        }
        else
        {
            System.out.println("Scalene");
        }
    }
}
