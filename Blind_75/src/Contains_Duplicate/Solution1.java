package Contains_Duplicate;

import java.util.HashSet;

public class Solution1 {
	public boolean hasDuplicate(int[] nums) {
		HashSet<Integer> seen = new HashSet<>();
		for (int ele : nums) {
			if (seen.contains(ele)) {
				return true;
			}
			seen.add(ele);
		}

		return false;
	}

	public static void main(String[] args) {
		int nums[] = { 1, 2, 3, 3 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.hasDuplicate(nums));
	}
}
