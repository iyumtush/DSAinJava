package BasicMaths;

import java.util.Scanner;

public class CheckNumisPalindrome {
	public static void Palindrome(int n)
	{
		boolean palindrome = false;
		int revNum = 0;
		int num = n;
		while(n>0)
		{
			int lastDigit = n%10;
			revNum = (revNum * 10) + lastDigit;
			n = n/10;
		}
		if(num == revNum)
		{
			palindrome = true;
		}
		System.out.println(palindrome);
	}

public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    Palindrome(n);
}
}
