class Solution {
    private int solve(int[] prices, int i, int n, int k, int[][] dp) {
        if (i == n) {
            return 0;
        }
        if (k == 0) {
            return 0;
        }

        if (dp[i][k] != -1) {
            return dp[i][k];
        }

        if (k % 2 == 0) { //buy
            int c1 = solve(prices, i + 1, n, k - 1, dp) - prices[i];
            int c2 = solve(prices, i + 1, n, k, dp);
            dp[i][k] = Math.max(c1, c2);
            return dp[i][k];
        }
        else { //sell
            int c1 = solve(prices, i + 1, n, k - 1, dp) + prices[i];
            int c2 = solve(prices, i + 1, n, k, dp);
            dp[i][k] = Math.max(c1, c2);
            return dp[i][k];
        }   
    }
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        k = k * 2;
        int[][] dp = new int[n + 1][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        int gain = solve(prices, 0, n, k, dp);
        return Math.max(0, gain);
    }
}