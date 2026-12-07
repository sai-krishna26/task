import java.util.LinkedHashSet;
import java.util.HashSet;

class RemoveDuplicates2
{
	public static void main(String[] args)
	{
		int[] arr={10,20,20,20,10,40,30,40};
		
		HashSet<Integer> set=new LinkedHashSet<>();
		for(int num:arr)
		{
			set.add(num);
		}
		
		System.out.println(set);
	}
}