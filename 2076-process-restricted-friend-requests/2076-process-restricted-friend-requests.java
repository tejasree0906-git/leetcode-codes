import java.util.*;

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        List<Integer>[] g = new List[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0], v = requests[i][1];
            g[u].add(v); g[v].add(u);

            boolean[] vis = new boolean[n];
            Deque<Integer> st = new ArrayDeque<>();
            st.push(u); vis[u] = true;
            while (!st.isEmpty()) {
                int x = st.pop();
                for (int y : g[x]) if (!vis[y]) { vis[y] = true; st.push(y); }
            }
            boolean ok = true;
            for (int[] r : restrictions) if (vis[r[0]] && vis[r[1]]) { ok = false; break; }

            if (ok) res[i] = true;
            else { g[u].remove(g[u].size() - 1); g[v].remove(g[v].size() - 1); }
        }
        return res;
    }
}