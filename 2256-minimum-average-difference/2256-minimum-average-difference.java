class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];

        int minIdx = 0;
        long minDiff = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i + 1] / (i + 1);
            int rightCount = n - i - 1;
            long rightAvg = rightCount == 0 ? 0 : (prefix[n] - prefix[i + 1]) / rightCount;
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                minIdx = i;
            }
        }
        return minIdx;
    }
}