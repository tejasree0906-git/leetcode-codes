import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone(); int gc = m;
        for (int i = 0; i < n; i++) if (g[i] == -1) g[i] = gc++;
        List<Integer>[] ia = new List[n], ga = new List[gc];
        for (int i = 0; i < n; i++) ia[i] = new ArrayList<>();
        for (int i = 0; i < gc; i++) ga[i] = new ArrayList<>();
        for (int v = 0; v < n; v++)
            for (int u : beforeItems.get(v)) {
                ia[u].add(v);
                if (g[u] != g[v]) ga[g[u]].add(g[v]);
            }
        int[] io = dfsOrder(n, ia), go = dfsOrder(gc, ga);
        if (io == null || go == null) return new int[0];
        List<Integer>[] mem = new List[gc];
        for (int i = 0; i < gc; i++) mem[i] = new ArrayList<>();
        for (int v : io) mem[g[v]].add(v);
        int[] res = new int[n]; int k = 0;
        for (int gr : go) for (int v : mem[gr]) res[k++] = v;
        return res;
    }

    // returns topological order, or null if there is a cycle
    private int[] dfsOrder(int N, List<Integer>[] adj) {
        int[] color = new int[N], it = new int[N], post = new int[N], stack = new int[N];
        int pc = 0;
        for (int s = 0; s < N; s++) {
            if (color[s] != 0) continue;
            int sp = 0; stack[sp++] = s; color[s] = 1;
            while (sp > 0) {
                int u = stack[sp - 1];
                if (it[u] < adj[u].size()) {
                    int v = adj[u].get(it[u]++);
                    if (color[v] == 1) return null;               // back edge = cycle
                    if (color[v] == 0) { color[v] = 1; stack[sp++] = v; }
                } else { color[u] = 2; post[pc++] = u; sp--; }
            }
        }
        int[] order = new int[N];
        for (int i = 0; i < N; i++) order[i] = post[N - 1 - i];
        return order;
    }
}