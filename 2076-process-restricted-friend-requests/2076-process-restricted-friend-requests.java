import java.util.*;

class Solution {
    int[] p, sz;
    int find(int x) {
        while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n]; sz = new int[n];
        for (int i = 0; i < n; i++) { p[i] = i; sz[i] = 1; }
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int a = find(requests[i][0]), b = find(requests[i][1]);
            if (a == b) { res[i] = true; continue; }
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(r[0]), y = find(r[1]);
                if ((x == a && y == b) || (x == b && y == a)) { ok = false; break; }
            }
            if (ok) {
                if (sz[a] < sz[b]) { int t = a; a = b; b = t; }
                p[b] = a; sz[a] += sz[b];
                res[i] = true;
            }
        }
        return res;
    }
}