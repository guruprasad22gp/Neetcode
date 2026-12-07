package Longest_Repeating_Character_Replacement;

public class Solution1 {
	public int characterReplacement(String s, int k) {
		int[] lastSeen = new int[26];

		int max = 0;
		int left = 0;
		int maxFreq = 0;
		for (int right = 0; right < s.length(); right++) {
			int idx = s.charAt(right) - 'A';
			lastSeen[idx]++;
			maxFreq = Math.max(maxFreq, lastSeen[idx]);

			while ((right - left + 1) - maxFreq > k) {
				lastSeen[s.charAt(left) - 'A']--;
				left++;
			}

			max = Math.max(max, right - left + 1);
		}

		return max;
	}

	public static void main(String[] args) {
		String s = "AAABABB";
		int k = 1;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.characterReplacement(s, k));
	}
}