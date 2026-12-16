package BasicHashing;

public class FindTheDifference {

	public static void findTheDifference(String s , String t , int[] hash , int index)
	{
		for(int i = 0 ; i < s.length() ; i++)
		{
			hash[s.charAt(i) - 'a']++;
		}

		for(int i =  0 ; i < t.length() ; i++)
		{
			index = t.charAt(i) - 'a';

			hash[index]--;

			if(hash[index] < 0)
			{
				System.out.println("New added character : "+t.charAt(i));
			}
		}
	}

	public static void main(String[] args) {

		String s = "abcd";
		String t = "abedc";
		int[] hash = new int[26];
		int index = 0;

		findTheDifference(s,t,hash,index);
	}
}
