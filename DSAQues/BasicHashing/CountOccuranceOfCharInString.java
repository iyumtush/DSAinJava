package BasicHashing;

import java.util.Scanner;
public class CountOccuranceOfCharInString {
	public static void CountOccuranceOfChar(String s , int[] hash , int q , Scanner sc )
	{
	
		for(int i = 0 ; i < s.length() ; i++)
		{
			hash[s.charAt(i) - 'a']++;
		}
		
		System.out.println("Enter the character of which you want count of occurance :");
		while(q-- > 0)
		{
		  char ch = sc.next().charAt(0);
		  System.out.println(hash[ch - 'a']);
		}
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String s = sc.nextLine();
		
		
		
		System.out.println("Enter the no.of.queris : ");
		int q = sc.nextInt();
		
		int[] hash = new int[26];
		
		
		CountOccuranceOfChar( s , hash ,  q ,  sc );
		sc.close();
		
	}

}
