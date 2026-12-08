import java.util.stream.IntStream;

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];

        return IntStream.range(0, n)
                .boxed()
                .min((a, b) -> {
                    int cmp = Long.compare(diff(prefix, n, a), diff(prefix, n, b));
                    return cmp != 0 ? cmp : Integer.compare(a, b);   // smallest index on ties
                })
                .get();
    }

    private long diff(long[] prefix, int n, int i) {
        long leftAvg = prefix[i + 1] / (i + 1);
        int rightCount = n - i - 1;
        long rightAvg = rightCount == 0 ? 0 : (prefix[n] - prefix[i + 1]) / rightCount;
        return Math.abs(leftAvg - rightAvg);
    }
}