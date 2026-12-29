class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        int[] suc = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
            suc[e[0]] |= 1 << e[1];
        }

        int size = 1 << n;
        int[] dp = new int[size];
        int[] ready = new int[size];                 // nodes that can be placed next
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int i = 0; i < n; i++)
            if (pre[i] == 0) ready[0] |= 1 << i;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int m = ready[mask]; m != 0; m &= m - 1) {
                int i = Integer.numberOfTrailingZeros(m);
                int next = mask | (1 << i);
                if (dp[next] < 0) {                  // build ready set only once
                    int r = ready[mask] ^ (1 << i);
                    for (int s = suc[i]; s != 0; s &= s - 1) {
                        int c = Integer.numberOfTrailingZeros(s);
                        if ((next & pre[c]) == pre[c]) r |= 1 << c;
                    }
                    ready[next] = r;
                }
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
            }
        }
        return dp[size - 1];
    }
}