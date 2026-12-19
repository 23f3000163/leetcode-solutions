class Solution {

    private int solve(int[] nums, int idx, int end, int[] dp) {
        if (idx > end) {
            return 0;
        }

        if (dp[idx] != -1) {
            return dp[idx];
        }
        
        int include = nums[idx] + solve(nums, idx + 2, end, dp);
        int noInclude = solve(nums, idx + 1, end, dp);

        dp[idx] = Math.max(include, noInclude);
        return dp[idx];
    }

    public int rob(int[] nums) {

        int n = nums.length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, - 1);

        if (n == 1) {
            return nums[0];
        }

        int case1 = solve(nums, 1, n - 1, dp);
        Arrays.fill(dp, - 1);
        int case2 = solve(nums, 0, n - 2, dp);
        return Math.max(case1, case2);
    }
}