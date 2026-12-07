package Container_With_Most_Water;

public class Solution1 {
	public int maxArea(int[] heights) {
		int maxFill = 0;
		int n = heights.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				maxFill = Math.max(maxFill, (j - i) * Math.min(heights[i], heights[j]));
			}
		}
		return maxFill;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 7, 2, 5, 4, 7, 3, 6 };
		Solution1 sol1 = new Solution1();

		System.out.println("Output: " + sol1.maxArea(nums));
	}
}