package BasicHashing;

import java.util.Scanner;

public class CheckIfAllCharactersHaveEqualOccurance {

	public static void areEqualOccurance(String s , int[] hash , int freq )
	{
		 freq = 0;
		 boolean areEqual = true;
		 for(int i = 0 ; i < s.length() ; i++)
		 {
			 hash[s.charAt(i) - 'a']++;
		 }
		 
		 for(int j = 0 ; j < 26 ; j++)
		 {
			 if(hash[j] == 0)
			 {
				 continue;
			 }
			 
			 if(freq==0)
			 {
				 freq = hash[j];
			 }else if(freq != hash[j])
			 {
				 areEqual = false;
			 }
		 }
		 
		 System.out.println("All Characters Have Equal Occurance : "+areEqual);
		
	}
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string in lowercase : ");
		String s = sc.nextLine();
		
		int[] hash = new int[26];
		
		areEqualOccurance(s ,  hash , 0);
		sc.close();
	}

}
