package BasicMaths;

import java.util.Scanner;

public class CheckPrimeNum {
	public static void CheckPrime(int n)
	{
		int count = 0;
		
		for(int i = 1 ; i <= Math.sqrt(n);i++)
		{
			if(n%i==0)
			{
				count++;
				if((n/i)!=i);
				{
					count++;
				}
			}
		}
		
		if(count <= 2)
		{
			System.out.println(n+" is an Prime number");
		}else
		{
			System.out.println(n+" is not an Prime number");

		}
	}
	
	public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    CheckPrime(n);

}
}
