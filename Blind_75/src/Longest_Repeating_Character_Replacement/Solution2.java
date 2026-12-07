package Longest_Repeating_Character_Replacement;

public class Solution2 {
	public int characterReplacement(String s, int k) {
		int maxLen = 0;
		int n = s.length();

		for (int i = 0; i < n; i++) {
			int[] lastSeen = new int[26];
			int maxFreq = 0;
			for (int j = i; j < n; j++) {
				int idx = s.charAt(j) - 'A';
				lastSeen[idx]++;
				maxFreq = Math.max(maxFreq, lastSeen[idx]);
				if ((j - i + 1) - maxFreq > k) {
					break;
				}

				maxLen = Math.max(maxLen, j - i + 1);
			}
		}

		return maxLen;
	}

	public static void main(String[] args) {
		String s = "AAABABB";
		int k = 1;

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.characterReplacement(s, k));
	}
}