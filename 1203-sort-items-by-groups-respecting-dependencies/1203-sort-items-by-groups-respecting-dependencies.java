import java.util.*;

class Solution {
    int[] head, nxt, to, in, q; int ec;

    void init(int N, int E) {
        head = new int[N]; Arrays.fill(head, -1);
        nxt = new int[E]; to = new int[E]; in = new int[N]; q = new int[N]; ec = 0;
    }
    void add(int u, int v) { to[ec] = v; nxt[ec] = head[u]; head[u] = ec++; in[v]++; }
    int[] kahn(int N) {
        int h = 0, t = 0;
        for (int i = 0; i < N; i++) if (in[i] == 0) q[t++] = i;
        while (h < t) {
            int u = q[h++];
            for (int e = head[u]; e != -1; e = nxt[e]) if (--in[to[e]] == 0) q[t++] = to[e];
        }
        return t == N ? q.clone() : null;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone(); int gc = m;
        for (int i = 0; i < n; i++) if (g[i] == -1) g[i] = gc++;
        int E = 0;
        for (List<Integer> l : beforeItems) E += l.size();

        init(n, E);
        for (int v = 0; v < n; v++) for (int u : beforeItems.get(v)) add(u, v);
        int[] io = kahn(n);
        if (io == null) return new int[0];

        init(gc, E);
        for (int v = 0; v < n; v++) for (int u : beforeItems.get(v)) if (g[u] != g[v]) add(g[u], g[v]);
        int[] go = kahn(gc);
        if (go == null) return new int[0];

        int[] start = new int[gc + 1];
        for (int i = 0; i < n; i++) start[g[i] + 1]++;
        for (int i = 0; i < gc; i++) start[i + 1] += start[i];
        int[] slot = new int[n], pos = start.clone();
        for (int v : io) slot[pos[g[v]]++] = v;                   // grouped, topo order kept inside
        int[] res = new int[n]; int k = 0;
        for (int gr : go) for (int s = start[gr]; s < start[gr + 1]; s++) res[k++] = slot[s];
        return res;
    }
}