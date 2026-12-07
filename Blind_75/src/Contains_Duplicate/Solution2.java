package Contains_Duplicate;

import java.util.Arrays;

public class Solution2 {
	public boolean hasDuplicate(int[] nums) {
		Arrays.sort(nums);
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] == nums[i - 1]) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		int nums[] = { 1, 2, 3, 3 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.hasDuplicate(nums));
	}
}
