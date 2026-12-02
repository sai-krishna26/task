//5. Prime number - divided by itself and 1
import java.util.Scanner;
class PrimeNumber
{
	public static void main(String[] values)
	{
		System.out.print("enter number to check is it prime number:");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		boolean res=primeCheck(number);
		System.out.println(res);
	}
	
	// static boolean primeCheck(int number)
	// {
		// if(number<=1)
		// {
			// return false;
		// }
		// if(number==2)
		// {
			// return true;
		// }
		// if(number%2==0)
		// {
			// return false;
		// }
		
		// for(int i=3;i*i<=number;i+=2)   
		// {
			// if(number%i==0)
			// {
				// return false;
			// }
		// }
		// return true;
	// }	
	
	
	static boolean primeCheck(int number)
	{
		if(number<=1)
		{
			return false;
		}
		if(number==2)
		{
			return true;
		}
		if(number%2==0)
		{
			return false;
		}
		
		for(int i=3;i<=Math.sqrt(number);i++)
		{
			if(number%i==0)
			{
				return false;
			}
		}
		return true;
	}
}
