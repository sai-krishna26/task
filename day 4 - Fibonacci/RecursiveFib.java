class RecursiveFib
//print first n terms of the fibonacci series
//if n=5 we have to print the 5 number from start of the series
{
	
	static long fibo(int n)
	{
	
		
		if(n<=1)
		{
			return n;
		}
		
		return fibo(n-1)+fibo(n-2);		
	}
	
	public static void main(String[] args)
	{
		int n=5;
		for(int i=0;i<n;i++)
			System.out.print(fibo(i)+" ");
	}
}
