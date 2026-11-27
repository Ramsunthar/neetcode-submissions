class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {                       // sell day is after buy day
                profit = Math.max(profit, prices[j] - prices[i]);   // only ever goes up
            }
        }
        return profit;
    }
}
