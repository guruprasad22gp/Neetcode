package Products_of_Array_Except_Self;

import java.util.Arrays;

public class Solution1 {
	public int[] productExceptSelf(int[] nums) {
		int n = nums.length;
		int[] prefix = new int[n];
		Arrays.fill(prefix, 1);
		for (int i = 1; i < n; i++) {
			prefix[i] = prefix[i - 1] * nums[i - 1];
		}

		int[] suffix = new int[n];
		Arrays.fill(suffix, 1);
		for (int i = n - 2; i >= 0; i--) {
			suffix[i] = suffix[i + 1] * nums[i + 1];
		}

		int[] res = new int[n];
		for (int i = 0; i < n; i++) {
			res[i] = suffix[i] * prefix[i];
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 4, 6 };
		Solution1 sol1 = new Solution1();
		int[] res = sol1.productExceptSelf(nums);
		System.out.println("Output: " + Arrays.toString(res));
	}
}