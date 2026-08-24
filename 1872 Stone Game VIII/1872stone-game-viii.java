class Solution {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;
        // build prefix sums in place
        for (int i = 1; i < n; i++) {
            stones[i] += stones[i - 1];
        }

        long dp = stones[n - 1];
        for (int i = n - 2; i >= 1; i--) {
            dp = Math.max(dp, (long) stones[i] - dp);
        }
        return (int) dp;
    }
}