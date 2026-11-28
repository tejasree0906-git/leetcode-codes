import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;
        long[] g = new long[n + 1];
        for (int f = 1; f <= n; f++) {
            long s = 0;
            for (int m = f; m <= n; m += f) s += cnt[m];
            g[f] = s - 1;
        }
        long[] key = new long[n];
        for (int i = 0; i < n; i++) key[i] = ((long) items[i][1] << 17) | i;
        Arrays.sort(key);
        long m = key[0] >> 17, rem = budget, a = 0;
        for (long k : key) {
            long p = k >> 17;
            int i = (int) (k & ((1 << 17) - 1));
            if (p >= 2 * m) break;
            long gi = g[items[i][0]], t = Math.min(gi, rem / p);
            a += t; rem -= t * p;
            if (t < gi) break;
        }
        return (int) (2 * a + rem / m);
    }
}