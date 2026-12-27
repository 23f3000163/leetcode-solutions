class Solution {
    private int solve(int val[], int wt[], int n, int i, int capacity, int[][] dp) {
        if (i == n) {
            return 0;
        }
        if (wt[i] > capacity) {
            return solve(val, wt, n, i + 1, capacity, dp); 
        }
        if (dp[i][capacity] != -1) {
            return dp[i][capacity];
        }
        
        int include = val[i] + solve(val, wt, n, i + 1, capacity - wt[i], dp);
        int exclude = solve(val, wt, n, i + 1, capacity, dp);
        
        dp[i][capacity] = Math.max(include, exclude);
        return dp[i][capacity];
    }
    public int knapsack(int W, int val[], int wt[]) {
        // code here
        int n = val.length;
        int[][] dp = new int[n][W + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(val, wt, n, 0, W, dp);
    }
}
