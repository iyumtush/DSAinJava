package BasicMaths;

import java.util.Scanner;

public class CountOfDigits {
	public static void CountDigtis(int n)
	{
		int count = 0;
		while(n>0)
		{
			int lastDigit = n % 10;
			count = count + 1;
			n = n / 10;
			
		}
		
		System.out.println(count);
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        CountDigtis(n);
	}

}
