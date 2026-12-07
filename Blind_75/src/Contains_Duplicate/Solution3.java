package Contains_Duplicate;

import java.util.HashMap;

public class Solution3 {
	public boolean hasDuplicate(int[] nums) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : nums) {
			if (map.containsKey(ele)) {
				return true;
			}
			map.put(ele, 1);
		}
		return false;
	}

	public static void main(String[] args) {
		int nums[] = { 1, 2, 3, 3 };
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.hasDuplicate(nums));
	}
}
