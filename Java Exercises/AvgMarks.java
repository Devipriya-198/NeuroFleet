import java.util.Scanner;
class AvgMarks
{
    public static void main(String[]args)
    {
        int a,b,c;
        Scanner M=new Scanner(System.in);
        System.out.println("Enter a,b,c");
        a=M.nextInt();
        b=M.nextInt();
        c=M.nextInt();
        if (((a+b+c)/3)<=100 && ((a+b+c)/3)>90)
        {
            System.out.println("yahoo");
        }
        else if (((a+b+c)/3)<=90 && ((a+b+c)/3)>80)
        {
            System.out.println("You are passed in First Class ");
        }
        else if (((a+b+c)/3)<=80 && ((a+b+c)/3)>70)
        {
            System.out.println("You are passed in Second Class");
        }
        else if (((a+b+c)/3)<=70 && ((a+b+c)/3)>50)
        {
            System.out.println("You are passed in Third Class");
        }
        else if (((a+b+c)/3)<=50 && ((a+b+c)/3)>35)
        {
            System.out.println("You are passed in Fourth Class");
        }
        else if (((a+b+c)/3)<=35)
        {
            System.out.println("Sorry! Try again");
        }
    }
}