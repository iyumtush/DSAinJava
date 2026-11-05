package Patterns;

import java.util.Scanner;

public class DiamondVoid {
	
	public static void DiamondVoid(int n)
	{
		for(int i = 1 ; i <= n ; i++)
		{
			for(int j = 0 ; j <= n - i ; j++)
			{
				System.out.print("*");
			}
			for(int j = 3 ; j < 2*i + 1 ; j++)
			{
				System.out.print(" ");
			}
			
			for(int j = 0 ; j <= n - i ; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
			for(int i = 1 ; i <= n ; i++)
			{
				for(int j = 0 ; j < i ; j++)
				{
					System.out.print("*");
				}
				for(int j = 1 ; j <= 2*n - 2*i ; j++)
				{
					System.out.print(" ");
				}
				
				for(int j = 0 ; j < i ; j++)
				{
					System.out.print("*");
				}
			
			System.out.println();
		}
	}

	public static void main(String[] args) {
		

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		DiamondVoid( n);

	}

}
