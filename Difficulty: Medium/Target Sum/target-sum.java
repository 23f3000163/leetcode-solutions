class Solution {
    public int totalWays(int[] arr, int target) {
        // code here
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }
        if (Math.abs(target) > sum) {
            return 0;
        }
        
        int s = 0;
        if ((sum + target) % 2 == 0) {
            s = (sum + target) / 2;
        } 
        else {
            return 0;
        }
        
        int[][] dp = new int[n + 1][s + 1];

        dp[n][0] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j <= s; j++) {
                if (arr[i] > j) {
                   dp[i][j] = dp[i + 1][j];
                }
                else {
                    dp[i][j] = dp[i + 1][j - arr[i]] + dp[i + 1][j];
                }
           }
       }
       return dp[0][s];
    }
}