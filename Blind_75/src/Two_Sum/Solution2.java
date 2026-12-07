package Two_Sum;

import java.util.Arrays;
import java.util.HashMap;

public class Solution2 {
	public int[] twoSum(int[] nums, int target) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			if (map.containsKey(nums[i])) {
				return new int[] { map.get(nums[i]), i };
			}
			map.put(target - nums[i], i);
		}

		return new int[] {};
	}

	public static void main(String[] args) {
		int[] nums = { 3, 4, 5, 6 };
		int target = 7;

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.twoSum(nums, target)));
	}
}