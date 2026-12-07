package BasicMaths;

import java.util.Scanner;

public class CountThePrimeUptoN {

	public static void CountPrimeNum(int n)
	{
		int count = 0;
		for(int i = 1 ; i<= n ; i++)
		{
			for(int j = 2 ; j<=i ; j++)
			{
				if(!(j%i==0))
				{
					count++;
				}
			}
		}
		
		System.out.println(count);
	}
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

	    int n = sc.nextInt();

	    CountPrimeNum(n);

	}
}
