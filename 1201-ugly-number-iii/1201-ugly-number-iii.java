class Solution {
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), bc = lcm(B, C), ac = lcm(A, C);
        long L = lcm(ab, C);                         // pattern repeats every L

        long perCycle = cnt(L, A, B, C, ab, bc, ac, L);   // ugly numbers in one cycle
        long fullCycles = (n - 1) / perCycle;
        long rem = (n - 1) % perCycle + 1;                // rank inside the cycle

        long lo = 1, hi = L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (cnt(mid, A, B, C, ab, bc, ac, L) >= rem) hi = mid;
            else lo = mid + 1;
        }
        return (int) (fullCycles * L + lo);
    }

    private long cnt(long x, long a, long b, long c,
                     long ab, long bc, long ac, long abc) {
        return x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;
    }
}