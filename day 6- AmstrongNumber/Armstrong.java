//6.Armstrong Number
//153= 1^3+5^3+3^3  == 1^(count of digits in number==3)+5^3+3^3
//1+125+27==153
import java.util.Scanner;

class Armstrong{
	public static void main(String[] values)
	{
		System.out.print("number to check Amstrong or not:");
		Scanner sc=new Scanner(System.in);
		long number=sc.nextLong();
		long number1=number;
		long total=0;
		
		int count=0;
		if(number>=0)
		{
			// long temp=number;
			// do
			// {
				// count++;
				// temp=temp/10;
			// }
			// 	while(temp!=0)
			// System.out.println("count: "+count);		
			
			if(number>0)
			{
				count=String.valueOf(number).length();
				//String str=""+number;
				//String str=Long.toString(number);
			}
			System.out.println("count: "+count);
			
			while(number>0)
			{
				long digit=number%10;
				total+=Math.pow(digit,count);
				//total+=myPow(digit,count);
				number=number/10;
			}
			
			System.out.println("total:"+total);
			if(number1==total)
			{
				System.out.println("its a Armstrong");
			}
			else
				System.out.println("its not a Armstrong");
			
		}
		else
		{
			System.out.println("negative numbers are excluded");
		}
	}
	
	static double myPow(long base, int exp)
	{
		double result=1;
		
		for(int i=0;i<exp;i++)
		{
			result=result*base;
		}
		return result;
	}
}