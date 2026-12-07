package Two_Integer_Sum_II;

import java.util.Arrays;
import java.util.HashMap;

public class Solution2 {
	public int[] twoSum(int[] numbers, int target) {
		int n = numbers.length;
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			int remaining = target - numbers[i];
			if (map.containsKey(remaining)) {
				return new int[] { map.get(remaining) + 1, i + 1 };
			}
			map.put(numbers[i], i);
		}

		return new int[] {};
	}

	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3, 4 };
		int target = 3;

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.twoSum(numbers, target)));
	}
}