package Patterns;

import java.util.Scanner;

public class LeftPyramid {

	public static void LeftPyramid(int n)
	{
		for(int i = 0 ; i < n ; i++)
		{
			
			for(int j = 0 ; j <=i ; j++)
			{
				System.out.print("*");
			}
			
			System.out.println();
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		 int t = sc.nextInt();
		 
		 for(int i = 0 ; i < t ; i++)	 
		 {
			 int n = sc.nextInt(); 
			 LeftPyramid(n);
		 }
	}
}
