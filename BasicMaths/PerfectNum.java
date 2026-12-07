package BasicMaths;

import java.util.Scanner;

public class PerfectNum {

	public static void PerfectNum(int n)
	{
		boolean isPerfect = false;
		int sumDiv = 0;
		for(int i = 1; i< n ; i++)
		{
			if(n%i==0)
			{
				sumDiv = sumDiv + i;
			}
		}
		
		if(sumDiv == n)	
		{
			isPerfect = true;
		}
		

		System.out.println(isPerfect);
	}
	
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        PerfectNum(n);
}
}