package Longest_Consecutive_Sequence;

import java.util.TreeSet;

public class Solution3 {
	public int longestConsecutive(int[] nums) {
		TreeSet<Integer> set = new TreeSet<>();
		for (int ele : nums) {
			set.add(ele);
		}

		int maxLen = 0;
		int count = 0;
		Integer prev = null;

		for (int ele : set) {
			if (prev != null && prev + 1 == ele) {
				count++;
			} else {
				count = 1;
			}
			prev = ele;
			maxLen = Math.max(maxLen, count);
		}

		return maxLen;
	}

	public static void main(String[] args) {
		int[] nums = { 0, 3, 2, 5, 4, 6, 1, 1 };
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.longestConsecutive(nums));
	}
}