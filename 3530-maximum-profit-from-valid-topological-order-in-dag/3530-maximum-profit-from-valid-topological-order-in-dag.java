class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] < 0) continue;              // unreachable state
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0 || (mask & pre[i]) != pre[i]) continue;
                int next = mask | (1 << i);
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
            }
        }
        return dp[(1 << n) - 1];
    }
}