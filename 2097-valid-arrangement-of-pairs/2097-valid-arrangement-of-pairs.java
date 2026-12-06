import java.util.*;

class Solution {
    private int[] head, nxt, to;
    private int[][] pairs, ans;
    private int k;

    public int[][] validArrangement(int[][] pairs) {
        this.pairs = pairs;
        int m = pairs.length;
        Map<Integer, Integer> id = new HashMap<>();
        int[] from = new int[m];
        to = new int[m];
        int cnt = 0;
        for (int i = 0; i < m; i++) {
            Integer a = id.get(pairs[i][0]);
            if (a == null) { a = cnt++; id.put(pairs[i][0], a); }
            Integer b = id.get(pairs[i][1]);
            if (b == null) { b = cnt++; id.put(pairs[i][1], b); }
            from[i] = a; to[i] = b;
        }
        head = new int[cnt];
        nxt = new int[m];
        int[] deg = new int[cnt];
        Arrays.fill(head, -1);
        for (int i = 0; i < m; i++) {
            nxt[i] = head[from[i]];
            head[from[i]] = i;
            deg[from[i]]++;
            deg[to[i]]--;
        }
        int s = from[0];
        for (int v = 0; v < cnt; v++) if (deg[v] == 1) { s = v; break; }
        final int start = s;

        ans = new int[m][];
        k = m;
        Thread t = new Thread(null, () -> dfs(start), "dfs", 1 << 28);
        t.start();
        try { t.join(); } catch (InterruptedException ignored) {}
        return ans;
    }

    private void dfs(int u) {
        while (head[u] != -1) {
            int e = head[u];
            head[u] = nxt[e];
            dfs(to[e]);
            ans[--k] = pairs[e];
        }
    }
}