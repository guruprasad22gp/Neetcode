package Container_With_Most_Water;

public class Solution2 {
	public int maxArea(int[] heights) {
		int maxFill = 0;
		int left = 0;
		int right = heights.length - 1;

		while (left < right) {
			maxFill = Math.max(maxFill, (right - left) * Math.min(heights[left], heights[right]));
			if (heights[left] < heights[right]) {
				left++;
			} else {
				right--;
			}
		}
		return maxFill;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 7, 2, 5, 4, 7, 3, 6 };
		Solution2 sol1 = new Solution2();

		System.out.println("Output: " + sol1.maxArea(nums));
	}
}