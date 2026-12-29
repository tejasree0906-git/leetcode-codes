class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        int[] dp = new int[1 << n];
        int[] queue = new int[1 << n];
        boolean[] seen = new boolean[1 << n];
        int head = 0, tail = 1;                      // queue starts with mask 0
        seen[0] = true;
        while (head < tail) {
            int mask = queue[head++];
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0 || (mask & pre[i]) != pre[i]) continue;
                int next = mask | (1 << i);
                if (!seen[next]) {
                    seen[next] = true;
                    queue[tail++] = next;
                }
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
            }
        }
        return dp[(1 << n) - 1];
    }
}