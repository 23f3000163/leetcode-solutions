class Solution {
    private int solve(int[] nums, int i, int n, int k, int[][] dp) {
        if (i == n) {
            return 0;
        }
        if (k == 0) {
            return 0;
        }

        if (dp[i][k] != -1) {
            return dp[i][k];
        }

        if (k == 2) { //buy
            int c1 = solve(nums, i + 1, n, k - 1, dp) - nums[i];
            int c2 = solve(nums, i + 1, n, k, dp);
            dp[i][k] = Math.max(c1, c2);
            return dp[i][k];
        }
        else { //sell
            int c1 = solve(nums, i + 1, n, k - 1, dp) + nums[i];
            int c2 = solve(nums, i + 1, n, k, dp);
            dp[i][k] = Math.max(c1, c2);
            return dp[i][k];
        }   
    }
    public int maximumDifference(int[] nums) {
        int n = nums.length;
        int k = 2;
        int[][] dp = new int[n + 1][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        int gain = solve(nums, 0, n, k, dp);
        if (gain != 0) {
            return gain;
        }
        return -1;
    }
}