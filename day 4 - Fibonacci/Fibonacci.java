//4.fibonacci series= numbers should be a sum of two previous numbers
//Q: print first n terms of the fibonacci series
//if n=5 we have to print the 5 number from start of the series

class Fibonacci
{
	public static void main(String[] args)
	{
		int n=0;
		long a=0;
		long b=1;
		if(n==0)
		{
			System.out.println("series for input "+n+":- ");
		}
		else if(n==1)
		{
			System.out.print("series for input "+n+":-0 ");
		}
		else
		{
			System.out.print("series for input "+n+":- ");
			System.out.print(a+" "+b+" ");
			for(int i=2;i<n;i++)
			{
				long c=a+b;
				System.out.print(c+" ");
				
				a=b;
				b=c;
			}
		}
	}
	
}

