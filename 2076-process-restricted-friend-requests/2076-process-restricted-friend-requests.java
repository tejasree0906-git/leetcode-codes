import java.util.*;

class Solution {
    static int find(int[] p, int x) { return p[x] == x ? x : (p[x] = find(p, p[x])); }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int[] tmp = parent.clone();
            int a = find(tmp, requests[i][0]), b = find(tmp, requests[i][1]);
            tmp[a] = b;
            boolean ok = true;
            for (int[] r : restrictions) {
                if (find(tmp, r[0]) == find(tmp, r[1])) { ok = false; break; }
            }
            if (ok) { parent = tmp; res[i] = true; }
        }
        return res;
    }
}