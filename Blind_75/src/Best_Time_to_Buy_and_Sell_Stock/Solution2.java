package Best_Time_to_Buy_and_Sell_Stock;

public class Solution2 {
	public int maxProfit(int[] prices) {
		int maxProfit = 0;
		int n = prices.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				maxProfit = Math.max(maxProfit, prices[j] - prices[i]);
			}
		}
		return maxProfit;
	}

	public static void main(String[] args) {
		int[] nums = { 10, 1, 5, 6, 7, 1 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.maxProfit(nums));
	}
}
