public class Solution {
    public long countCommas(long n) {
        long[][] breakpoints = new long[17][3]; // {lo, hi, commasPerNum}
        long lo = 1;
        for (int d = 1; d <= 16; d++) {
            long hi = pow10(d) - 1;
            breakpoints[d - 1] = new long[]{lo, hi, (d - 1) / 3};
            lo = pow10(d);
        }

        long total = 0;
        for (long[] bp : breakpoints) {
            long rangeLo = bp[0], rangeHi = bp[1], commas = bp[2];
            if (n < rangeLo) break;
            total += (Math.min(n, rangeHi) - rangeLo + 1) * commas;
        }
        return total;
    }

    private long pow10(int d) {
        long result = 1;
        for (int i = 0; i < d; i++) result *= 10;
        return result;
    }
}