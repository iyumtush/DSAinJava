package Patterns;

import java.util.Scanner;

public class SquarePattern 
{
	
	public static void  SquarePattern(int n)
	{
		for(int i = 0; i < n ; i++)
		{
			for(int j = 0 ; j < n ; j++)
			{
				System.out.print('*');
			}
			
			System.out.println();
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		
		int t = sc.nextInt();
		
		
		for(int i = 0 ; i < t ; i++)  //This part runs the program for t no.of test cases
		{
			int n = sc.nextInt(); // this takes value of n for t cases
			SquarePattern(n);
		}
	}
}
