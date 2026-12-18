class Solution {
    private long[] xs, tm, tb;
    private boolean[] has;

    private long eval(long m, long b, int idx) { return m * xs[idx] + b; }

    private void insert(int node, int l, int r, long m, long b) {
        if (!has[node]) { tm[node] = m; tb[node] = b; has[node] = true; return; }
        int mid = (l + r) >>> 1;
        boolean lef = eval(m, b, l) < eval(tm[node], tb[node], l);
        boolean mi  = eval(m, b, mid) < eval(tm[node], tb[node], mid);
        if (mi) { long t = tm[node]; tm[node] = m; m = t; t = tb[node]; tb[node] = b; b = t; }
        if (l == r) return;
        if (lef != mi) insert(2 * node, l, mid, m, b);
        else insert(2 * node + 1, mid + 1, r, m, b);
    }

    private long query(int idx, int n) {
        int node = 1, l = 0, r = n - 1;
        long res = Long.MAX_VALUE;
        while (true) {
            if (has[node]) res = Math.min(res, eval(tm[node], tb[node], idx));
            if (l == r) break;
            int mid = (l + r) >>> 1;
            if (idx <= mid) { node = 2 * node; r = mid; }
            else { node = 2 * node + 1; l = mid + 1; }
        }
        return res;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1], C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        xs = new long[n];                       // query x for dp[j] is at index j-1
        for (int j = 1; j <= n; j++) xs[j - 1] = P[j] + k;
        tm = new long[4 * n];
        tb = new long[4 * n];
        has = new boolean[4 * n];

        insert(1, 0, n - 1, 0, (long) k * C[n]); // line for i = 0
        long dp = 0;
        for (int j = 1; j <= n; j++) {
            dp = P[j] * C[j] + query(j - 1, n);
            if (j < n) insert(1, 0, n - 1, -C[j], dp + (long) k * C[n]);
        }
        return dp;
    }
}