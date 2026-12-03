//1.Reversing a String

class ReverseString
{
	// static String input="a bc!$#8_/*~ e";
	// static String output="";
	
	// public static void main(String[] args)
	// {
	// for(int i=input.length()-1;i>=0;i--)
	// {
		// output+=input.charAt(i);
	// }
	// System.out.println("input:"+input);
	// System.out.println("output:"+output);
	// }
	
	
	
	
	
	public static void main(String[] args)
	{
		String str="a bc!$#8_/*~ e";
		
		StringBuilder revStr=new StringBuilder();
		for(int i=str.length()-1;i>=0;i--)
		{
			revStr.append(str.charAt(i));
		}
		System.out.println(str);
		System.out.println(revStr);
	}

	

	// public static void main(String[] args)
	// {
		// String str="a bc!$#8_/*~ e";
		
		// StringBuilder str1=new StringBuilder(str);  or
		//StringBuilder str1=new StringBuilder();      
		//for(int i=0;i<str.length();i++)
		//{
		//	str1.append(str.charAt(i));
		//}
		// System.out.println(str);
		// str1.reverse();
		// System.out.println(str1);
	// }
	
	
	
}


