class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n];
        long[] suf = new long[n];

        pre[0] = nums[0];
        for (int i = 1; i < n; i++) pre[i] = pre[i - 1] + nums[i];

        suf[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suf[i] = suf[i + 1] + nums[i];

        int minIdx = 0;
        long minDiff = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long leftAvg = pre[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : suf[i + 1] / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                minIdx = i;
            }
        }
        return minIdx;
    }
}