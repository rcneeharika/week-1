import java.util.Scanner;
class SqrtX
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        long i=0;

        while((i+1)*(i+1)<=x)
        {
            i++;
        }

        System.out.println(i);
        sc.close();
    }
}