package Search_in_Rotated_Sorted_Array;

public class Solution1 {
	public static void main(String[] args) {
		int[] nums = { 3, 4, 5, 6, 1, 2 };
		int target = 1;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.search(nums, target));
	}

	public int search(int[] nums, int target) {
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == target) {
				return i;
			}
		}

		return -1;
	}
}
