import java.util.Scanner;
class Armstrong
{
	public static void main(String [] args)
	{
		int d=0,n,r;
		Scanner f= new Scanner(System.in);
		System.out.println("enter value");
		n=f.nextInt();
		int t;
		int m;
		m=t=n;
		while(n>0)
	{	n=n/10;
		d++;
	}
		double S=0;
		while(t>0)
	{
		r=t%10;
		S=S+Math.pow(r,d);
		t=t/10;
	}
	if (m==S)
	{
		System.out.print("number is armstrong");
	}
		else 
	{
		System.out.print("not an arm");
	}
	}
}