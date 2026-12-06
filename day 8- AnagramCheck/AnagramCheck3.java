//8.Anagram check type 3
import java.util.*;
class AnagramCheck3
{
	static boolean anagramCheck(String a, String b)
	{
		if(a.length()!=b.length())
		{
			return false;
		}
		
		char[] a1=a.toCharArray();
		char[] b1=b.toCharArray();
		
		for(int i=0;i<a1.length;i++)
		{
			for(int j=i+1;j<=a1.length-1;j++)
			{
				if(a1[i]>a1[j])   
				{
					char temp= a1[i];
					a1[i]=a1[j];
					a1[j]=temp;
				}
			}
		}
		
		String sorteda1=new String(a1);
		System.out.println(sorteda1);
		
		Arrays.sort(b1);
		System.out.println(b1);
		
		if(sorteda1.equals(new String(b1)))
		{			
			return true;
		}
		
		return false;
	}
	
	
	public static void main(String[] args)
	{
		System.out.println("true=anagram"+"\n"+"false=not anagram"+"\n\n"+"the result of anagramCheck is:");
		
		boolean result=anagramCheck("abcd","dcba");
		System.out.println(result);
	}
}