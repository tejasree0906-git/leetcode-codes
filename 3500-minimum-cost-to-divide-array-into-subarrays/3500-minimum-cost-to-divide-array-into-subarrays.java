class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1], C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        long[] M = new long[n + 1], B = new long[n + 1]; // lines: y = M*x + B
        int head = 0, tail = 0;
        M[tail] = 0;
        B[tail] = (long) k * C[n];
        tail++;

        for (int j = 1; j <= n; j++) {
            long x = P[j] + k;
            while (tail - head >= 2 && M[head + 1] * x + B[head + 1] <= M[head] * x + B[head]) head++;
            long dp = P[j] * C[j] + M[head] * x + B[head];
            if (j == n) return dp;

            long m = -C[j], b = dp + (long) k * C[n];
            while (tail - head >= 2
                    && (b - B[tail - 2]) * (M[tail - 2] - M[tail - 1])
                       <= (B[tail - 1] - B[tail - 2]) * (M[tail - 2] - m)) {
                tail--;
            }
            M[tail] = m;
            B[tail] = b;
            tail++;
        }
        return 0;
    }
}