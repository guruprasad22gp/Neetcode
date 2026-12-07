package ThreeSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution2 {
	public List<List<Integer>> threeSum(int[] nums) {
		List<List<Integer>> res = new ArrayList<>();
		int n = nums.length;
		Arrays.sort(nums);

		for (int i = 0; i < n - 2; i++) {
			if (i > 0 && nums[i] == nums[i - 1]) {
				continue;
			}

			int j = i + 1;
			int k = n - 1;
			while (j < k) {
				while (j < k && j - 1 > i && nums[j] == nums[j - 1]) {
					j++;
				}

				while (k > j && k + 1 < n && nums[k] == nums[k + 1]) {
					k--;
				}
				if (j >= k) {
					break;
				}

				int sum = nums[i] + nums[j] + nums[k];
				if (sum == 0) {
					List<Integer> ans = new ArrayList<>();
					ans.add(nums[i]);
					ans.add(nums[j]);
					ans.add(nums[k]);
					res.add(ans);
					j++;
					k--;
				} else if (sum < 0) {
					j++;
				} else {
					k--;
				}
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { -2, 0, 0, 2, 2 };
		Solution2 sol1 = new Solution2();
		List<List<Integer>> res = sol1.threeSum(nums);
		for (List<Integer> ls : res) {
			System.out.println("Output:" + ls);
		}
	}
}
