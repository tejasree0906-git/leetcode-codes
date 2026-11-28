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
        int[][] s = items.clone();
        Arrays.sort(s, (a, b) -> Integer.compare(a[1], b[1]));
        long m = s[0][1], rem = budget, a = 0, best = rem / m;
        for (int[] it : s) {
            long p = it[1], gi = g[it[0]], t = Math.min(gi, rem / p);
            a += t; rem -= t * p;
            best = Math.max(best, 2 * a + rem / m);
            if (t < gi) break;
        }
        return (int) best;
    }
}