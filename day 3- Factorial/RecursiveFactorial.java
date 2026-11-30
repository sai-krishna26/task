//3. Recursive Factorial

class RecursiveFactorial
{
	static long fact(int n)
	{
		if(n==0 || n==1)
		{
			return 1;
		}
		
		return n*fact(n-1);
	}
	
	public static void main(String[] args)
	{
		long result=fact(5);
		System.out.println(result);
	}
	
}