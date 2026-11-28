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
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        long m = Long.MAX_VALUE;
        for (int[] it : items) { pq.offer(it); m = Math.min(m, it[1]); }
        long rem = budget, a = 0;
        while (!pq.isEmpty()) {
            int[] it = pq.poll();
            long p = it[1];
            if (p >= 2 * m) break;
            long gi = g[it[0]], t = Math.min(gi, rem / p);
            a += t; rem -= t * p;
            if (t < gi) break;
        }
        return (int) (2 * a + rem / m);
    }
}