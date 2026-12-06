//9. Second Largest Number

import java.util.*;

class SecondLargestNumber
{
	Integer finder(int[] arr)
	{
		if(arr==null || arr.length<2)
		{
			return null;
		}
		
		Arrays.sort(arr); //54,54,54,54,54
		
		for(int i=arr.length-1; i>0; i--)
		{
			if(arr[i]!=arr[i-1])
			{
				return arr[i-1];
			}
		}
		return null;	
	}
	
	
	public static void main(String[] args)
	{
		SecondLargestNumber secondLargestNumber = new SecondLargestNumber();
		int arr[]={};
		
	
		Integer result=secondLargestNumber.finder(arr);
		if(result!=null)
		{
		System.out.println("Second Largest element: "+result);
		}
		else
			System.out.println("Second largest element not found");
			
	}
}