package Valid_Anagram;

public class Solution2 {
	public boolean isAnagram(String s, String t) {
		if (s.length() != t.length()) {
			return false;
		}
		int[] freq = new int[26];
		for (char ch : s.toCharArray()) {
			freq[ch - 'a']++;
		}

		for (char ch : t.toCharArray()) {
			if (freq[ch - 'a'] == 0) {
				return false;
			}

			freq[ch - 'a']--;
		}

		return true;

	}

	public static void main(String[] args) {
		String s = "racecar";
		String t = "carrace";

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.isAnagram(s, t));
	}
}