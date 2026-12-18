class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int count = 0;
        int lastEnd = Integer.MIN_VALUE;

        for (int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];

            if (start < lastEnd) {
                count++;
                lastEnd = Math.min(lastEnd, end);
            } else {
                lastEnd = end;
            }
        }
        return count;
    }
}