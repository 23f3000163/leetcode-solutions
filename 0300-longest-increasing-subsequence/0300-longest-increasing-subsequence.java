class Solution {
    private int solve(int[] nums, int n, int i, int prev, int[][] dp) {
        if (i == n) {
            return 0;
        }

        if(prev != -1 && dp[i][prev + 1] != -1) {
            return dp[i][prev + 1];
        }

        if (prev == -1 || nums[i] > nums[prev]) {
            int c1 = 1 + solve(nums, n, i + 1, i, dp);
            int c2 = solve(nums, n, i + 1, prev, dp);
            dp[i][prev + 1] = Math.max(c1, c2);
            return dp[i][prev + 1];
        }
        else {
            dp[i][prev + 1] = solve(nums, n, i + 1, prev, dp);
            return dp[i][prev + 1];
        }
    }

    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n + 1][n + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(nums, n, 0, -1, dp);
    }
}