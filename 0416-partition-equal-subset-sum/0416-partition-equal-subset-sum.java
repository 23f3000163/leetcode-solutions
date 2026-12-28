class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + nums[i];
        }
        
        int s = 0;
        
        if (sum % 2 == 0) {
            s = sum / 2;
        } else {
            return false;
        }
        
        boolean[][] dp = new boolean[n + 1][s + 1];

        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 1; j <= s; j++) {
                if (nums[i] > j) {
                    dp[i][j] = dp[i + 1][j];
                }
                else {
                    dp[i][j] = dp[i + 1][j - nums[i]] || dp[i + 1][j];
                }
            }
        }
        return dp[0][s];
    }
}