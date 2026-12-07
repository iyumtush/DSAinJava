package BasicMaths;

import java.util.Scanner;

public class CheckForArmstrongNum {
	
	public static void checkArmstrongNum(int n)
	{
		int count = 0;
		int dupli = n;
		int lastDigit = 1;
		int lastDigitCube = 0;
		int sum = 0 ;
		while(n > 0)
		{
			lastDigit = n%10;
			lastDigitCube = (lastDigit * lastDigit * lastDigit);
			sum = sum + lastDigitCube;
			n = n/10;
		}
	   
		if(dupli == sum)
		{
			System.out.println("Amstrong Num");
		}else
		{
			System.out.println("Not an Amstrong Num ");
		}
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

	    int n = sc.nextInt();

	    checkArmstrongNum(n);

	}

}
