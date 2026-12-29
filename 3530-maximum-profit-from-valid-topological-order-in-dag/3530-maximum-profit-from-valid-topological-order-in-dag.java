class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        int size = 1 << n;
        int[] sum = new int[size];
        for (int mask = 1; mask < size; mask++)
            sum[mask] = sum[mask & (mask - 1)] + score[Integer.numberOfTrailingZeros(mask)];

        int total = sum[size - 1];
        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] < 0) continue;
            int gain = dp[mask] + total - sum[mask]; // every unplaced node earns once more
            for (int m = (size - 1) ^ mask; m != 0; m &= m - 1) {
                int i = Integer.numberOfTrailingZeros(m);
                if ((mask & pre[i]) == pre[i])
                    dp[mask | (1 << i)] = Math.max(dp[mask | (1 << i)], gain);
            }
        }
        return dp[size - 1];
    }
}