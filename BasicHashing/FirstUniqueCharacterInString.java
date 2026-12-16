package BasicHashing;

import java.util.Scanner;

public class FirstUniqueCharacterInString {

	public static void firstUniqueChar(String s , int[] hash )
	{

		int fUniqueIndex = -1;

		for(int i = 0 ; i < s.length() ; i++)
		{
			hash[s.charAt(i) - 'a']++;
		}

		for(int  i = 0 ; i < s.length() ; i++)
		{
			if(hash[s.charAt(i) - 'a'] == 1)
			{
				fUniqueIndex = i;
				System.out.println("Index of the character that occur once in the string : "+fUniqueIndex);
				break;
			}

		}
		System.out.println("No unique character");
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String s = sc.nextLine();

		int[] hash = new int[26];

		firstUniqueChar(s , hash);
		sc.close();
	}
}
