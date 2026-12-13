class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int steps = 0;
        int currentEnd = 0;
        int farthest = 0;

        if (n == 1) {
            return 0;
        }

        for (int i = 0; i < n; i++) {
            if (i == n - 1) {
                break;
            }
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                steps += 1;
                currentEnd = farthest;
            }   
        } 
        return steps;
    }
}