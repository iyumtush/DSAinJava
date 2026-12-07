package BasicMaths;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class FindNDivisors {
	public static void FindDivisors(int n)
	{
	
		ArrayList <Integer> divisors = new ArrayList<>();
		
		for(int i = 1; i<= Math.sqrt(n) ; i++)
		{
			if(n % i == 0)
			{
				divisors.add(i);
				
				if((n/i) != i)
				{
					divisors.add(n/i);
				}
			}
		}
		
	System.out.println(divisors);
		
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        FindDivisors(n);

	}

}
