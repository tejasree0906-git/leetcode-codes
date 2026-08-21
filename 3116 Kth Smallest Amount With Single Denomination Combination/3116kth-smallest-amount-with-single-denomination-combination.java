class Solution {
    public long findKthSmallest(int[] coins, int k) {
        int n = coins.length;
        long[] lcm = new long[1 << n];
        long[] subsetLcm = new long[1 << n];
        
        for (int mask = 1; mask < (1 << n); mask++) {
            int lowBit = mask & (-mask);
            int idx = Integer.numberOfTrailingZeros(lowBit);
            int prevMask = mask ^ lowBit;
            if (prevMask == 0) {
                subsetLcm[mask] = coins[idx];
            } else {
                subsetLcm[mask] = lcm(subsetLcm[prevMask], coins[idx]);
                // overflow guard: cap at a large sentinel since amounts fit in long range anyway
                if (subsetLcm[mask] > (long) 2e9 * 30) {
                    subsetLcm[mask] = Long.MAX_VALUE / 2;
                }
            }
        }
        
        long lo = 1, hi = (long) coins[0] * k; // upper bound safe start
        for (int c : coins) hi = Math.min(hi, (long) c * k);
        // safer: just set hi generously
        hi = (long) 2_000_000_000L * 25L; // k up to 2e9, coin up to 25
        
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countLE(mid, subsetLcm, n) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        
        return lo;
    }
    
    private long countLE(long x, long[] subsetLcm, int n) {
        long count = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            int bits = Integer.bitCount(mask);
            long l = subsetLcm[mask];
            long term = (l > x) ? 0 : x / l;
            if (bits % 2 == 1) {
                count += term;
            } else {
                count -= term;
            }
        }
        return count;
    }
    
    private long gcd(long a, long b) {
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }
    
    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}