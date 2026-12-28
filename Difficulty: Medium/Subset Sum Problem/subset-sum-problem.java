class Solution {
    private boolean solve(int arr[], int i, int n, int sum, Boolean[][] dp) {
        if (i == n) {
            if (sum == 0) {
                return true;
            } else {
                return false;
            }
        }
        
        if (dp[i][sum] != null) {
            return dp[i][sum];
        }
        
        if (arr[i] > sum) {
            return dp[i][sum] = solve(arr, i + 1, n, sum, dp);
        }
        
        boolean include = solve(arr, i + 1, n, sum - arr[i], dp);
        boolean noInclude = solve(arr, i + 1, n, sum, dp);
        
        dp[i][sum] = (include || noInclude);
        return dp[i][sum];
    }
    static boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n = arr.length;
        Boolean[][] dp = new Boolean[n + 1][sum + 1];
        return new Solution().solve(arr, 0, n, sum, dp);
    }
}