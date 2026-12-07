package Best_Time_to_Buy_and_Sell_Stock;

public class Solution1 {
	public int maxProfit(int[] prices) {
		int maxProfit = 0;
		int min = Integer.MAX_VALUE;
		for (int i = 0; i < prices.length; i++) {
			min = Math.min(min, prices[i]);
			maxProfit = Math.max(maxProfit, prices[i] - min);
		}

		return maxProfit;
	}

	public static void main(String[] args) {
		int[] nums = { 10, 1, 5, 6, 7, 1 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.maxProfit(nums));
	}
}
