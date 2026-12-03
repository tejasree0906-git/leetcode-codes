import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone(); int gc = m;
        for (int i = 0; i < n; i++) if (g[i] == -1) g[i] = gc++;
        List<Integer>[] members = new List[gc], gAdj = new List[gc], iAdj = new List[n];
        for (int i = 0; i < gc; i++) { members[i] = new ArrayList<>(); gAdj[i] = new ArrayList<>(); }
        for (int i = 0; i < n; i++) { iAdj[i] = new ArrayList<>(); members[g[i]].add(i); }
        int[] gIn = new int[gc], iIn = new int[n];
        for (int v = 0; v < n; v++)
            for (int u : beforeItems.get(v)) {
                if (g[u] == g[v]) { iAdj[u].add(v); iIn[v]++; }
                else { gAdj[g[u]].add(g[v]); gIn[g[v]]++; }
            }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < gc; i++) if (gIn[i] == 0) q.add(i);
        int[] res = new int[n]; int k = 0, doneG = 0;
        while (!q.isEmpty()) {
            int gr = q.poll(); doneG++;
            Deque<Integer> iq = new ArrayDeque<>();
            for (int v : members[gr]) if (iIn[v] == 0) iq.add(v);
            int cnt = 0;
            while (!iq.isEmpty()) {
                int u = iq.poll(); res[k++] = u; cnt++;
                for (int v : iAdj[u]) if (--iIn[v] == 0) iq.add(v);
            }
            if (cnt < members[gr].size()) return new int[0];     // cycle inside the group
            for (int ng : gAdj[gr]) if (--gIn[ng] == 0) q.add(ng);
        }
        return doneG == gc ? res : new int[0];                    // cycle between groups
    }
}