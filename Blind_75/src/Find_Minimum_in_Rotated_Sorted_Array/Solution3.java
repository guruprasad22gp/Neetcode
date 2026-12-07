package Find_Minimum_in_Rotated_Sorted_Array;

public class Solution3 {
	public int findMin(int[] nums) {
		int low = 0;
		int high = nums.length - 1;

		while (low < high) {
			int mid = low + (high - low) / 2;
			if (nums[mid] < nums[high]) {
				high = mid;
			} else {
				low = mid + 1;
			}
		}

		return nums[low];
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2 };

		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.findMin(nums));
	}
}