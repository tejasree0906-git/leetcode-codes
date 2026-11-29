import java.util.*;

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] comp = new int[n];
        for (int i = 0; i < n; i++) comp[i] = i;
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int cu = comp[requests[i][0]], cv = comp[requests[i][1]];
            if (cu == cv) { res[i] = true; continue; }
            boolean ok = true;
            for (int[] r : restrictions) {
                int a = comp[r[0]], b = comp[r[1]];
                if ((a == cu && b == cv) || (a == cv && b == cu)) { ok = false; break; }
            }
            if (ok) {
                for (int j = 0; j < n; j++) if (comp[j] == cv) comp[j] = cu;
                res[i] = true;
            }
        }
        return res;
    }
}