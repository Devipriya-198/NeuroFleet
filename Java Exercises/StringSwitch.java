import java.util.Scanner;
class StringSwitch
{
 public static void main(String []args)
 {
   Scanner f=new Scanner(System.in);
   System.out.println("enter sub name");
   String name=f.next();

   switch(name)
   {
	case"MFCS":
	  System.out.println("Ramani Mam");
	  break;
	case"DS":
	  System.out.println("Seenu");
	  break;
	case"OOPS":
	  System.out.println("Rams");
	  break;
	case"PSDS":
	  System.out.println("Sri");
	  break;
	case"CA":
	  System.out.println("Kalidas sir");
	  break;
	default:
	  System.out.println("not valid");
	  break;
     }
  }
}
	