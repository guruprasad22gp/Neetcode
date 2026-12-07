package Find_Minimum_in_Rotated_Sorted_Array;

public class Solution2 {
	public int findMin(int[] nums) {
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] < nums[i - 1]) {
				return nums[i];
			}
		}

		return nums[0];
	}

	public static void main(String[] args) {
		int[] nums = { 3, 4, 5, 6, 1, 2 };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.findMin(nums));
	}
}