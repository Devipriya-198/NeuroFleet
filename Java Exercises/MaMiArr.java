import java.util.Scanner;
class MaMiArr
{
  public static void main(String[]args)
  {
	Scanner f=new Scanner(System.in);
	System.out.println("enter the length of array");
	int n=f.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<n;i++)
	{
	  System.out.println("enter "+i+ " elements");
	  arr[i]=f.nextInt();
	}
	int max=Integer.MIN_VALUE;
	int min=Integer.MAX_VALUE;
	for(int i:arr)
	{
	 if(i>max)
	 {
	   max=i;
	 }
	 if(i<min)
	 {
	   min=i;
	 }
	}
	System.out.println("the max value is" +max);
	System.out.println("the min value is"+min);
	
   }
}