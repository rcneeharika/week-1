
import java.util.Scanner;
class MissingNumber
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];

        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }

        int expectedSum=n*(n+1)/2;
        int actualSum=0;

        for(int i=0;i<n;i++)
        {
            actualSum=actualSum+a[i];
        }

        System.out.println(expectedSum-actualSum);
        sc.close();
    }
}
