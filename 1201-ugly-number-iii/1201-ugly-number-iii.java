class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), bc = lcm(B, C), ac = lcm(A, C);
        long abc = lcm(ab, C);

        long lo = 1;
        long hi = (long) n * Math.min(A, Math.min(B, C));
        while (lo < hi) {
            long mid = (lo + hi) >>> 1;
            if (count(mid, A, B, C, ab, bc, ac, abc) >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int) lo;
    }

    private long count(long x, long a, long b, long c,
                       long ab, long bc, long ac, long abc) {
        return x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}