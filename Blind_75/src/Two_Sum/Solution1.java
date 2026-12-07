package Two_Sum;

import java.util.Arrays;

public class Solution1 {
	public int[] twoSum(int[] nums, int target) {
		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] + nums[j] == target) {
					return new int[] { i, j };
				}
			}
		}
		return new int[] {};
	}

	public static void main(String[] args) {
		int[] nums = { 3, 4, 5, 6 };
		int target = 7;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.twoSum(nums, target)));
	}
}