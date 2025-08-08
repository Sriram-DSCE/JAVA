package Alphabetic_based;

public class diamond
{
    public static void main(String[] args) {
        int n=5;
        int ans=65;
        for(int i=0;i<=n;++i)
        {

            for(int k=1;k<=n-i;++k)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;++j)
            {

                System.out.print((char)(ans+i-j));

            }
            for(int j=1;j<i;++j)
            {
                System.out.print((char)(ans+j));

            }
            System.out.println( );
        }


        for(int i=n-1;i>=1;--i)
        {

            for(int k=1;k<=n-i;++k)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;++j)
            {
                int a=i-j;
                System.out.print((char)(ans+a));

            }
            for(int j=1;j<i;++j)
            {
                System.out.print((char)(ans+j));

            }
            System.out.println( );
        }
    }
}