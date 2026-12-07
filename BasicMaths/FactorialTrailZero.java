package BasicMaths;

import java.util.Scanner;

public class FactorialTrailZero {

	public static void trailZero(int n)
	{
		int count = 0;  // The no.of pair of 5*2 in any number are 
                        // are the no.of zero's in that number.
		while(n>=5)
		{
			n = n/5;
			count = count + n;
		}
		System.out.println(count);
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		trailZero(n);
		
		
	}

}
