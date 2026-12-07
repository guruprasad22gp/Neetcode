package Valid_Anagram;

import java.util.Arrays;

public class Solution3 {
	public boolean isAnagram(String s, String t) {
		if (s.length() != t.length()) {
			return false;
		}
		char[] arr1 = s.toCharArray();
		Arrays.sort(arr1);

		char[] arr2 = t.toCharArray();
		Arrays.sort(arr2);

		return new String(arr1).equals(new String(arr2));
	}

	public static void main(String[] args) {
		String s = "racecar";
		String t = "carrace";

		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.isAnagram(s, t));
	}
}