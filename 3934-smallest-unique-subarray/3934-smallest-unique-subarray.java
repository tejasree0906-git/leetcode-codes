import java.util.*;

class Solution {
    static final long MOD = (1L << 61) - 1;
    long[] h, pw;

    static long mul(long a, long b) {
        long hi = Math.multiplyHigh(a, b), lo = a * b;
        long r = (lo & MOD) + ((lo >>> 61) | (hi << 3));
        r = (r & MOD) + (r >>> 61);
        return r >= MOD ? r - MOD : r;
    }

    boolean has(int L, int n) {
        int m = n - L + 1;
        long[] a = new long[m];
        for (int i = 0; i < m; i++) {
            long r = h[i + L] - mul(h[i], pw[L]);
            a[i] = r < 0 ? r + MOD : r;
        }
        Arrays.sort(a);
        for (int i = 0; i < m; i++) {
            boolean samePrev = i > 0 && a[i] == a[i - 1];
            boolean sameNext = i + 1 < m && a[i] == a[i + 1];
            if (!samePrev && !sameNext) return true;
        }
        return false;
    }

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        long B = 1_000_003L + new Random().nextInt(1_000_000);
        h = new long[n + 1];
        pw = new long[n + 1];
        pw[0] = 1;
        for (int i = 0; i < n; i++) {
            h[i + 1] = (mul(h[i], B) + nums[i]) % MOD;
            pw[i + 1] = mul(pw[i], B);
        }
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (has(mid, n)) hi = mid; else lo = mid + 1;
        }
        return lo;
    }
}