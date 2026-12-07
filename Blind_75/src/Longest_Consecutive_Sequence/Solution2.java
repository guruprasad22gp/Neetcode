package Longest_Consecutive_Sequence;

import java.util.HashSet;

public class Solution2 {
	public int longestConsecutive(int[] nums) {
		HashSet<Integer> set = new HashSet<>();
		for (int ele : nums) {
			set.add(ele);
		}

		int maxLen = 0;

		for (int ele : set) {
			if (!set.contains(ele - 1)) {
				int count = 1;
				int x = ele;

				while (set.contains(x + 1)) {
					count++;
					x = x + 1;
				}

				maxLen = Math.max(maxLen, count);
			}
		}

		return maxLen;
	}

	public static void main(String[] args) {
		int[] nums = { 0, 3, 2, 5, 4, 6, 1, 1 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.longestConsecutive(nums));
	}
}