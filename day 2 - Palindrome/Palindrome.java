//2. Palindrome

class Palindrome
{
	// public static void main(String[] args)
	// {
		// String word="ABCD";
		// StringBuffer rev=new StringBuffer();
		
		// for(int i=word.length()-1;i>=0;i--)
		// {
			// rev.append(word.charAt(i));
		// }
		
		// String revCon=rev.toString();

		
		// if(word.equals(revCon))
		// {
			// System.out.println(word+"  -> Palindrome");
		// }
		// else
		// {
			// System.out.println(word+"  -> Not Palindrome");	
		// }
	// }
	
	
	
	public static void main(String[] value)
	{
		String word="";
		// if(word.length()==0)
		// {
			// System.out.println("its a palindrome");
			// return;
		// }
		
		// else if(word.charAt(0)!= word.charAt(word.length()-1))
		// {
			// System.out.println("its not a palindrome");
		// }
		
		// else
		// {
			for(int i=0,j=word.length()-1;i<j;i++,j--)
			{
				{
					if(word.charAt(i)!= word.charAt(j))
					{
						System.out.println("its not a palindrome");
						return;
					}
				}
			}
			System.out.println("its a palindrome");
			
		//}
	}
}



