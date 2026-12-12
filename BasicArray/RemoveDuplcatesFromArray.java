package BasicArray;

import java.util.Scanner;

public class RemoveDuplcatesFromArray {

	public static void RemoveDuplicates(int[] nums)
	{
		int j = 0;
		
		for(int i = 1 ; i < nums.length ; i++)
		{
			if(nums[i]!=nums[j])
			{
				j++;
				nums[j] =  nums[i];
			}
		}
		j = j+1;
		
		System.out.println("Count of Unique Elements : "+j);
		
		System.out.println("Unique Elements : ");
		
		for(int i = 0 ; i < j ; i++)
		{
			System.out.println(nums[i]);
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		
		int n = sc.nextInt();
		int[] nums = new int[n];
		
		System.out.println("Enter the elements");
		
		for(int i = 0 ; i < n ; i++)
		{
			nums[i] = sc.nextInt();
		}
		RemoveDuplicates(nums);
}
}
