class Solution {
    static boolean equalPartition(int arr[]) {
        // code here
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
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
                if (arr[i] > j) {
                    dp[i][j] = dp[i + 1][j];
                }
                else {
                    dp[i][j] = dp[i + 1][j - arr[i]] || dp[i + 1][j];
                }
            }
        }
        return dp[0][s];
    }
}