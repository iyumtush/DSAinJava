package BasicMaths;

import java.util.Scanner;

public class ReverseOfNum {

	public static void RevNum(int n)
	{

		int sign = 1;
		if(n < 0)
		{
			 sign = -1;
			n = - n;
		}
		int revNum = 0;
		while(n>0)
		{
			int lastDigit = n % 10;
			
			revNum = (revNum * 10) + lastDigit;
			
			n = n/10;
		}
		
		System.out.println(revNum * sign);

		
	}
	 public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

      RevNum(n);
    
    
	 }
}
