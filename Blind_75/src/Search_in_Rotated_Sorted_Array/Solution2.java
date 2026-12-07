package Search_in_Rotated_Sorted_Array;

public class Solution2 {
	public static void main(String[] args) {
		int[] nums = { 3, 4, 5, 6, 1, 2 };
		int target = 1;

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.search(nums, target));
	}

	public int search(int[] nums, int target) {
		int low = 0;
		int high = nums.length - 1;

		while (low <= high) {
			int mid = low + (high - low) / 2;
			if (nums[mid] == target) {
				return mid;
			}
			if (nums[low] <= nums[mid]) {
				if (nums[low] <= target && target < nums[mid]) {
					high = mid;
				} else {
					low = mid + 1;
				}
			} else {
				if (nums[mid] < target && target <= nums[high]) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}
		}

		return -1;
	}

}
