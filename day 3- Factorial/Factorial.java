//3.FACTORIAL
import java.util.Scanner;

class Factorial
{
	// public static void main(String[] args)
	// {
		// Scanner sc=new Scanner(System.in);
		// System.out.println("Factorial Finder");
		// System.out.println("Enter the number: ");
		// int n=sc.nextInt();//if String--> nextLine()
		
		
		// int f=1;
		
		// for(int i=1;i<=n;i++)
		// {
			// f=f*i;
		// }
		// System.out.println(n+"! = "+f);		
		
	// }
	
	
	void fact(int n)
	{
		int a=n;
		int f=1;
		
		while(a>0)
		{
			f=f*a;
			a--;
		}
		System.out.println(n+"! = "+f);
	}
	
	public static void main(String[] args)
	{
		System.out.println("Enter the number:");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		
		
		Factorial factorial=new Factorial();
		if(num>=0)
		{
			factorial.fact(num);
		}
		else
		{
			System.out.println("negatives are not allowed");
		}
	}
}