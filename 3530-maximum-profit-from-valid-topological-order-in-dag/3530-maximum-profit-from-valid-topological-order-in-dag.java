class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] suc = new int[n];
        for (int[] e : edges) suc[e[0]] |= 1 << e[1];
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            int size = Integer.bitCount(mask);
            for (int m = mask; m != 0; m &= m - 1) {
                int i = Integer.numberOfTrailingZeros(m);
                int prev = mask ^ (1 << i);
                // i can be last only if none of its successors is already placed
                if (dp[prev] < 0 || (suc[i] & prev) != 0) continue;
                dp[mask] = Math.max(dp[mask], dp[prev] + score[i] * size);
            }
        }
        return dp[(1 << n) - 1];
    }
}