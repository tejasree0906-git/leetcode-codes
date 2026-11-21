import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<Integer>[] ch = new List[n];
        for (int i = 0; i < n; i++) ch[i] = new ArrayList<>();
        for (int x = 1; x < n; x++) ch[parent[x]].add(x);

        int[] np = parent.clone();
        int[] last = new int[26];                    // closest ancestor per letter
        Arrays.fill(last, -1);
        find(0, ch, s, last, np);

        List<Integer>[] nch = new List[n];
        for (int i = 0; i < n; i++) nch[i] = new ArrayList<>();
        for (int x = 1; x < n; x++) nch[np[x]].add(x);
        int[] ans = new int[n];
        size(0, nch, ans);
        return ans;
    }

    private void find(int u, List<Integer>[] ch, String s, int[] last, int[] np) {
        int c = s.charAt(u) - 'a', saved = last[c];
        if (u != 0 && saved != -1) np[u] = saved;
        last[c] = u;
        for (int v : ch[u]) find(v, ch, s, last, np);
        last[c] = saved;                             // backtrack
    }

    private int size(int u, List<Integer>[] ch, int[] ans) {
        int sz = 1;
        for (int c : ch[u]) sz += size(c, ch, ans);
        return ans[u] = sz;
    }
}