class Reverse
{
	public static void main(String[] args)
	{
		String input="Ab bd9re";
		StringBuilder sb=new StringBuilder();
		for(int i=input.length()-1;i>=0;i--)
		{
			sb.append(input.charAt(i));
		}
		System.out.println(sb);
	}
}

internal algorithm of reverse()
time complexity
concatenation
