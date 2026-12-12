package BasicArray;

import java.util.Scanner;

public class FindSecondLargestNum {

	public static void FindSecondLargest(int[] nums)
	{
		
		int largest = nums[0];
        int secondLargestElement = -1;

        for(int i = 1 ; i < nums.length ; i++)
        {
  
            if(nums[i] > largest)
            {
                secondLargestElement = largest;
                largest = nums[i];
            }
            else if(nums[i] < largest && nums[i] > secondLargestElement)
            {
                 secondLargestElement = nums[i];
            }
        	
        }
//		int largest = 0 ;
//		int slargest = -1 ;
//		
//		for(int i = 1 ; i < nums.length ; i++) 
//		{
//			if(largest < nums[i])
//			{
//				largest = nums[i];
//			}
//		}
//		for(int i = 1 ; i < nums.length ; i++)
//		{
//			if(nums[i] > slargest && nums[i]!= largest)
//			{
//				slargest = nums[i];
//			}
//		}
	
		System.out.println("The Second largest element : "+secondLargestElement);
				
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = sc.nextInt();
	
		int[] nums = new int[n];
		
		System.out.println("Enter element in array : ");
		for(int i = 0 ; i < n ; i++)
		{
			nums[i] = sc.nextInt();
		}
		
		FindSecondLargest(nums);
	}

}
