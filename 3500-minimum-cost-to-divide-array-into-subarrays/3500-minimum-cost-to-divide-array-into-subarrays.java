class Solution {
    private int n, k;
    private long[] P, C, memo;

    // f(i): min cost to split elements i..n-1, groups starting at i
    private long f(int i) {
        if (i == n) return 0;
        if (memo[i] != -1) return memo[i];
        long best = Long.MAX_VALUE;
        for (int j = i + 1; j <= n; j++) {
            long v = P[j] * (C[j] - C[i]) + (long) k * (C[n] - C[i]) + f(j);
            if (v < best) best = v;
        }
        return memo[i] = best;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        this.n = nums.length;
        this.k = k;
        P = new long[n + 1];
        C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        memo = new long[n + 1];
        java.util.Arrays.fill(memo, -1);
        return f(0);
    }
}