class Solution {
    private int n;
    private int[] pre, score, memo;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        memo = new int[1 << n];
        Arrays.fill(memo, -1);
        return solve(0);
    }

    // best profit obtainable from the nodes not yet in mask
    private int solve(int mask) {
        if (mask == (1 << n) - 1) return 0;
        if (memo[mask] != -1) return memo[mask];
        int pos = Integer.bitCount(mask) + 1, best = 0;
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) != 0 || (mask & pre[i]) != pre[i]) continue;
            best = Math.max(best, score[i] * pos + solve(mask | (1 << i)));
        }
        return memo[mask] = best;
    }
}