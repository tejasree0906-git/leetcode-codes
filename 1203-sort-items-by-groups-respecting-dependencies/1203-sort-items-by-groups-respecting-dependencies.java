import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone(); int gc = m;
        for (int i = 0; i < n; i++) if (g[i] == -1) g[i] = gc++;
        List<Integer>[] ia = new List[n], ga = new List[gc];
        for (int i = 0; i < n; i++) ia[i] = new ArrayList<>();
        for (int i = 0; i < gc; i++) ga[i] = new ArrayList<>();
        int[] iin = new int[n], gin = new int[gc];
        for (int v = 0; v < n; v++)
            for (int u : beforeItems.get(v)) {
                ia[u].add(v); iin[v]++;
                if (g[u] != g[v]) { ga[g[u]].add(g[v]); gin[g[v]]++; }
            }
        int[] io = kahn(n, ia, iin), go = kahn(gc, ga, gin);
        if (io.length < n || go.length < gc) return new int[0];
        List<Integer>[] mem = new List[gc];
        for (int i = 0; i < gc; i++) mem[i] = new ArrayList<>();
        for (int v : io) mem[g[v]].add(v);
        int[] res = new int[n]; int k = 0;
        for (int gr : go) for (int v : mem[gr]) res[k++] = v;
        return res;
    }

    private int[] kahn(int N, List<Integer>[] adj, int[] in) {
        int[] q = new int[N]; int h = 0, t = 0;
        for (int i = 0; i < N; i++) if (in[i] == 0) q[t++] = i;
        while (h < t) { int u = q[h++]; for (int v : adj[u]) if (--in[v] == 0) q[t++] = v; }
        return t == N ? q : Arrays.copyOf(q, t);
    }
}