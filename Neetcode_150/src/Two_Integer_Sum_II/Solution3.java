package Two_Integer_Sum_II;

import java.util.Arrays;

public class Solution3 {
	public int[] twoSum(int[] numbers, int target) {
		int n = numbers.length;
		int i = 0;
		int j = n - 1;

		while (i < j) {
			int sum = numbers[i] + numbers[j];
			if (sum == target) {
				return new int[] { i + 1, j + 1 };
			} else if (sum < target) {
				i++;
			} else {
				j--;
			}
		}

		return new int[] {};
	}

	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3, 4 };
		int target = 3;

		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + Arrays.toString(sol1.twoSum(numbers, target)));
	}
}