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
        TreeMap<Integer, Long> units = new TreeMap<>();
        for (int[] it : items) units.merge(it[1], g[it[0]], Long::sum);
        long m = units.firstKey(), rem = budget, a = 0;
        for (Map.Entry<Integer, Long> e : units.entrySet()) {
            long p = e.getKey();
            if (p >= 2 * m) break;
            long c = e.getValue(), t = Math.min(c, rem / p);
            a += t; rem -= t * p;
            if (t < c) break;
        }
        return (int) (2 * a + rem / m);
    }
}
