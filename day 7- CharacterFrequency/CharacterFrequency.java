//7.characterFrequency
//we have to count the character frequency
import java.util.*;
class CharacterFrequency
{
	public static void main(String[] args)
	{
		
	String str="progpamming";
	
	HashMap<Character, Integer> hash=new HashMap<>();
	for(int i=0;i<str.length();i++)
	{
		
		hash.put(str.charAt(i),hash.getOrDefault(str.charAt(i),0)+1);
	}
	for(Map.Entry<Character, Integer> entry:hash.entrySet())
	{
		char key=entry.getKey();
		int	value=entry.getValue();
		System.out.println(key+"-"+value);
	}
	}
}