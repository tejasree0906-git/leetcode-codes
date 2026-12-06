import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        Map<Integer, Integer> id = new HashMap<>();
        int[] from = new int[m], to = new int[m];
        int cnt = 0;
        for (int i = 0; i < m; i++) {
            Integer a = id.get(pairs[i][0]);
            if (a == null) { a = cnt++; id.put(pairs[i][0], a); }
            Integer b = id.get(pairs[i][1]);
            if (b == null) { b = cnt++; id.put(pairs[i][1], b); }
            from[i] = a; to[i] = b;
        }

        int[] head = new int[cnt], nxt = new int[m], deg = new int[cnt];
        Arrays.fill(head, -1);
        for (int i = 0; i < m; i++) {
            nxt[i] = head[from[i]];
            head[from[i]] = i;
            deg[from[i]]++;
            deg[to[i]]--;
        }
        int start = from[0];
        for (int v = 0; v < cnt; v++) if (deg[v] == 1) { start = v; break; }

        int[] vs = new int[m + 1], es = new int[m + 1];
        int sp = 0;
        vs[sp] = start; es[sp] = -1; sp++;
        int k = m;
        int[][] ans = new int[m][];
        while (sp > 0) {
            int u = vs[sp - 1];
            if (head[u] != -1) {
                int e = head[u];
                head[u] = nxt[e];
                vs[sp] = to[e]; es[sp] = e; sp++;
            } else {
                sp--;
                if (es[sp] != -1) ans[--k] = pairs[es[sp]];   // fill from the end, no reverse needed
            }
        }
        return ans;
    }
}