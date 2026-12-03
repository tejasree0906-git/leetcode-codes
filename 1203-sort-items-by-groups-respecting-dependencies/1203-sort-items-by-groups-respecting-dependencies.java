import java.util.*;

class Solution {
    private int[] topo(int N, int[] from, int[] to, int E) {
        int[] deg = new int[N], start = new int[N + 1], adj = new int[E];
        for (int e = 0; e < E; e++) { deg[to[e]]++; start[from[e] + 1]++; }
        for (int i = 0; i < N; i++) start[i + 1] += start[i];
        int[] p = start.clone();
        for (int e = 0; e < E; e++) adj[p[from[e]]++] = to[e];
        int[] q = new int[N]; int h = 0, t = 0;
        for (int i = 0; i < N; i++) if (deg[i] == 0) q[t++] = i;
        while (h < t) {
            int u = q[h++];
            for (int k = start[u]; k < start[u + 1]; k++) if (--deg[adj[k]] == 0) q[t++] = adj[k];
        }
        return t == N ? q : null;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone(); int gc = m;
        for (int i = 0; i < n; i++) if (g[i] == -1) g[i] = gc++;
        int E = 0;
        for (List<Integer> l : beforeItems) E += l.size();
        int[] fu = new int[E], fv = new int[E], gu = new int[E], gv = new int[E];
        int ge = 0, k = 0;
        for (int v = 0; v < n; v++)
            for (int u : beforeItems.get(v)) {
                fu[k] = u; fv[k++] = v;
                if (g[u] != g[v]) { gu[ge] = g[u]; gv[ge++] = g[v]; }
            }
        int[] io = topo(n, fu, fv, E), go = topo(gc, gu, gv, ge);
        if (io == null || go == null) return new int[0];

        int[] grank = new int[gc], irank = new int[n];
        for (int i = 0; i < gc; i++) grank[go[i]] = i;
        for (int i = 0; i < n; i++) irank[io[i]] = i;
        Integer[] items = new Integer[n];
        for (int i = 0; i < n; i++) items[i] = i;
        Arrays.sort(items, (a, b) -> grank[g[a]] != grank[g[b]] ? grank[g[a]] - grank[g[b]] : irank[a] - irank[b]);
        int[] res = new int[n];
        for (int i = 0; i < n; i++) res[i] = items[i];
        return res;
    }
}