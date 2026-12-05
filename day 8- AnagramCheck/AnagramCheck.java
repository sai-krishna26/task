//8. Anagram check
import java.util.*;
class AnagramCheck
{
	public static void main(String[] args)
	{
		String str1="aabb";
		String str2="abab";
		
		if(str1.length()!=str2.length())
		{
			System.out.println("its not a anagram");
		}
		else
		{
			HashMap<Character,Integer> map1=new HashMap<>();		
			for(int i=0;i<str1.length();i++)
			{
				Character c1=str1.charAt(i);
				
				
				map1.put(c1,map1.getOrDefault(c1,0)+1);
				
			
			}
				
			HashMap<Character,Integer>map2=new HashMap<>();
			for(int i=0;i<str2.length();i++)
			{
				Character c2=str2.charAt(i);
				
				map2.put(c2,map2.getOrDefault(c2,0)+1);
			}
			
			if(map1.entrySet().equals(map2.entrySet()))
			{
				System.out.println("its a anagram");
			}
			else
			{
				System.out.println("its not a anagram");
			}
		}
		
	}
}