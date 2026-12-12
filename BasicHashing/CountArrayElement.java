package BasicHashing;

import java.util.Scanner;

public class CountArrayElement {

	public static void CountOccuranceOfElement(int[] arr , int[] hash , int q , Scanner sc)
	{
		
		for(int i = 0 ; i < arr.length ; i++)
		{
			hash[arr[i]] += 1;
		}
		
		System.out.println("Enter the numbers of which count you want : ");
		while(q-- > 0)
		{
			int number = sc.nextInt();
			System.out.println(hash[number]);
		}
		System.out.println("Count check limt is over... ");
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter the element of array : ");
		for(int i = 0 ; i < n ;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		int[] hash = new int[13];
		
		System.out.println("Enter how many numbers count you want : ");
		int q = sc.nextInt();
		
		CountOccuranceOfElement( arr , hash , q , sc);
		
		sc.close();
	}
}
