import java.util.Scanner;
class Prime
{
    public static void main(String[ ] args)
    {
        int i,n,c=0;
        Scanner f=new Scanner(System.in);
        System.out.println("\n enter n");
        n=f.nextInt();
        for(i=1;i<=n;i++)
	{
	  if(n%i==0)
	  c++;
         }
          if(c==2)
	{
	 System.out.println("prime");
	}
	else
	{
	  System.out.println("not a prime");
	}
    }
}