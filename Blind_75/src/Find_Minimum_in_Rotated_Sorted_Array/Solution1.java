package Find_Minimum_in_Rotated_Sorted_Array;

import java.util.Arrays;

public class Solution1 {
	public int findMin(int[] nums) {
		Arrays.sort(nums);
		return nums[0];
	}

	public static void main(String[] args) {
		int[] nums = { 4, 5, 0, 1, 2, 3 };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.findMin(nums));
	}
}