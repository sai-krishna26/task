//8. Anagram check--type 2
import java.util.*;
class AnagramCheck2
{
	public static void main(String[] args)
	{
		String str1="qqrr";
		String str2="qrqr";
		
		if(str1.length()!=str2.length())
		{
			System.out.println("its not a anagram");
			return;
		}
		HashMap<Character,Integer> map=new HashMap<>();		
		for(int i=0;i<str1.length();i++)
		{
			Character c1=str1.charAt(i);
			Character c2=str2.charAt(i);
			
			map.put(c1,map.getOrDefault(c1,0)+1);  	
			map.put(c2,map.getOrDefault(c2,0)-1);				
		}
		
		for(int count:map.values())
		{
			if(count!=0)
			{
				System.out.println("its not a anagram");
				return;
			}
		}
		System.out.println("its a anagram");
	
		
	}
}