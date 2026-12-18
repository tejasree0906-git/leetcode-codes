class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1], C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        long[] M = new long[n + 1], B = new long[n + 1];
        int size = 0;
        M[size] = 0;
        B[size] = (long) k * C[n];
        size++;

        for (int j = 1; j <= n; j++) {
            long x = P[j] + k;
            int lo = 0, hi = size - 1;          // values along the hull are unimodal in x
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (M[mid] * x + B[mid] <= M[mid + 1] * x + B[mid + 1]) hi = mid;
                else lo = mid + 1;
            }
            long dp = P[j] * C[j] + M[lo] * x + B[lo];
            if (j == n) return dp;

            long m = -C[j], b = dp + (long) k * C[n];
            while (size >= 2
                    && (b - B[size - 2]) * (M[size - 2] - M[size - 1])
                       <= (B[size - 1] - B[size - 2]) * (M[size - 2] - m)) {
                size--;
            }
            M[size] = m;
            B[size] = b;
            size++;
        }
        return 0;
    }
}