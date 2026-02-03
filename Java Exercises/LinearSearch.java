import java.util.Scanner;
class LinearSearch
{
  public static void main(String [] args)
  {
	Scanner f=new Scanner(System.in);
	System.out.println("length of arr");
	int n=f.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<n;i++)
	{
		System.out.println("enter "+i+" elements");
		arr[i]=f.nextInt();
	}
	System.out.println("enter targer element:");
	int target=f.nextInt();
	for(int i=0;i<arr.length;i++)
	{
	if(arr[i]==target)
	{
	 System.out.println("The element "+target+" is at the index value"+i);
	 return ;
	}
	else
	 System.out.println("the element does not exist in the given array elements");
	}
     }
}