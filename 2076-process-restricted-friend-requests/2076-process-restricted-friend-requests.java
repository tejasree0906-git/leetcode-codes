import java.util.*;

class Solution {
    int[] p;
    int find(int x) { return p[x] == x ? x : (p[x] = find(p[x])); }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int pu = find(requests[i][0]), pv = find(requests[i][1]);
            if (pu == pv) { res[i] = true; continue; }
            boolean ok = true;
            for (int[] r : restrictions) {
                int px = find(r[0]), py = find(r[1]);
                if ((px == pu && py == pv) || (px == pv && py == pu)) { ok = false; break; }
            }
            if (ok) { p[pu] = pv; res[i] = true; }
        }
        return res;
    }
}