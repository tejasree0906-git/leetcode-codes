import java.util.function.LongUnaryOperator;

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        final long A = a, B = b, C = c;
        final long ab = lcm(A, B), bc = lcm(B, C), ac = lcm(A, C);
        final long abc = lcm(ab, C);

        LongUnaryOperator count = x ->
                x / A + x / B + x / C - x / ab - x / bc - x / ac + x / abc;

        return (int) firstAtLeast(n, count);
    }

    // smallest x such that f(x) >= target
    private long firstAtLeast(long target, LongUnaryOperator f) {
        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (f.applyAsLong(mid) >= target) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}