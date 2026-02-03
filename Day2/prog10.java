public class prog10 {
	public static void main(String args[ ])
	{
		String t = "abcde", s = "ace";
		System.out.println("Given String t is " + t);
		System.out.println("Given String s is " + s);
		System.out.print("Is s a subsequence of t ? " + isSubSequence(t,s));
	}

	static boolean isSubSequence(String t,String s)
	{
		int i, j;   // i to refer to characters of string t and j to refer to  characters of string s
		i = 0; j = 0;
		// continue the process of searching till one of the strings is not exhausted
		while (i < t.length() && j < s.length())
		{
			if (t.charAt(i) == s.charAt(j))  // if char matches, move ahead in s
				j++;

			i++;
		}
		
		if (j == s.length())
			return true;

		return false;
		
		//return j==s.length();   // 1 step
	}
}