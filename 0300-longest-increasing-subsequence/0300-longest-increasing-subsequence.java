class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = 1;

            for (int j = 0; j < i; j++) {
               if (nums[j] < nums[i]) {
                    ans[i] = Math.max(ans[i], ans[j] + 1);
                }
            }
        }
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (ans[i] > max) {
                max = ans[i];
            }
        }
        return max;
    }
}