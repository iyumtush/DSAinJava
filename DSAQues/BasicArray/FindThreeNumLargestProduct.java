package BasicArray;

import java.util.Scanner;

public class FindThreeNumLargestProduct {
	public static void MaxThreeProduct(int [] nums)
	{
		int largest = nums[0];
		for(int i = 1 ; i < nums.length ; i++)
		{
			if(largest < nums[i])
			{
				largest = nums[i];
			}
		}
		System.out.println(largest);
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		
		int n = sc.nextInt();
		int[] nums = new int[n];
		
		System.out.println("Enter the elements");
		
		for(int i = 1 ; i < n ; i++)
		{
			nums[i] = sc.nextInt();
		}
		MaxThreeProduct(nums);
		
	}

}
