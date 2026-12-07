//10. Remove Duplicates from Array
import java.util.*;
class RemoveDuplicates
{
	public static void main(String[] args)
	{
		int[] arr={10,20,20,20,10,40,30,40};
		int[] newArr=new int[arr.length];
		int count=0;
		
		for(int i=0;i<arr.length;i++)
		{
			boolean isDuplicate=false;
			for(int j=0;j<count;j++)
			{
				if(arr[i]==newArr[j])
				{
					isDuplicate=true;
					break;
				}
			}
			
			if(!isDuplicate)
			{
				newArr[count]=arr[i];
				count++;
			}
		}  
		int[] temp=Arrays.copyOf(newArr,count);
		System.out.println(Arrays.toString(temp));
	}
}

//newArr=  10,20,40,30,0,0,0,0,