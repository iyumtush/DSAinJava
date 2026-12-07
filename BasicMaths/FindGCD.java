package BasicMaths;

import java.util.Scanner;

public class FindGCD {

	public static void FindGCD(int num1 , int num2)
	{
		int gcd = 0;
		int n = 0;
		if(num1 > num2)
		{
			n = num2;
		}else
		{
			n = num1;
		}
		for(int i  = 1 ; i <= n ; i++)
		{
			if(num1 % i == 0 && num2 % i == 0)
			{
				gcd = i;
			}
		}
		System.out.println(gcd);
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

	    int num1 = sc.nextInt();
	    int num2 = sc.nextInt();


	    FindGCD(num1,num2);

	}

			
}
