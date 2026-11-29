import java.util.*;

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] comp = new int[n];
        List<Integer>[] members = new List[n];
        Set<Integer>[] banned = new HashSet[n];
        for (int i = 0; i < n; i++) {
            comp[i] = i;
            members[i] = new ArrayList<>(List.of(i));
            banned[i] = new HashSet<>();
        }
        for (int[] r : restrictions) { banned[r[0]].add(r[1]); banned[r[1]].add(r[0]); }

        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int a = comp[requests[i][0]], b = comp[requests[i][1]];
            if (a == b) { res[i] = true; continue; }
            if (members[a].size() < members[b].size()) { int t = a; a = b; b = t; }
            boolean ok = true;
            for (int m : members[b]) if (banned[a].contains(m)) { ok = false; break; }
            if (ok) {
                for (int m : members[b]) { comp[m] = a; members[a].add(m); }
                banned[a].addAll(banned[b]);
                members[b].clear(); banned[b].clear();
                res[i] = true;
            }
        }
        return res;
    }
}