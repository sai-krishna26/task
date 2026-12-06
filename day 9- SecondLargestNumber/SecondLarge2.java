import java.util.*;

class SecondLarge2
{
	public static void main(String[] args)
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the array size:");
		int size=sc.nextInt();
		
		System.out.println("enter "+size+" numbers for array:");	
		int[] arr=new int[size];
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		System.out.println("current arr: " + Arrays.toString(arr));
		
		sc.close();
		
		Integer large=null;//20,
		Integer secondLarge=null;//10
		
		//1,20,10,-1
		for(int i=0;i<size;i++) 
		{
			if(large==null || arr[i]>large)
			{
				secondLarge=large;
				large=arr[i];
			}
			else if(arr[i]<large &&  (secondLarge==null || arr[i]>secondLarge))
			{
				secondLarge=arr[i];
			}
		}
		if(secondLarge==null)
		{
			System.out.println("second largest not found");
		}
		else
		{
			System.out.println("second large :"+secondLarge);
		}
	}
}