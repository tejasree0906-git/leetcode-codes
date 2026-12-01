class Solution {
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long[] v = {a, b, c};
        long[] l = new long[8];          // l[mask] = lcm of chosen numbers
        for (int mask = 1; mask < 8; mask++) {
            long cur = 1;
            for (int i = 0; i < 3; i++) {
                if ((mask & (1 << i)) != 0) cur = lcm(cur, v[i]);
            }
            l[mask] = cur;
        }

        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long cnt = 0;
            for (int mask = 1; mask < 8; mask++) {
                long term = mid / l[mask];
                cnt += (Integer.bitCount(mask) % 2 == 1) ? term : -term;
            }
            if (cnt >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int) lo;
    }
}