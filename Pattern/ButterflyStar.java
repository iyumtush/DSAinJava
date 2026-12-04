package Patterns;

import java.util.Scanner;

public class ButterflyStar
{

	public static void ButterflyStar(int n)
	{
		for(int i = 1 ; i<= 2*n - 1 ; i++)
		{
			int star = i;
			if(i>n)
			{
				star = 2*n - i;
			}
			for(int j = 1; j <= star; j++)
			{
				System.out.print("*");
			}
			
			int space = 2*n - 2*i;
			
			if(n <= i)
			{
				space = 2*i - 2*n ;
			}
			
			for(int j = 0 ; j < space; j++)
			{
				System.out.print(" ");
			}
			
			if(i>n)
			{
				star = 2*n - i;
			}
			for(int j = 1; j <= star; j++)
			{
				System.out.print("*");
			}
			System.out.println();	
		}
		
	}
	public static void main(String[] args) 
	{

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		ButterflyStar(n);
    }
}