import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        int[] head = new int[n], next = new int[n];
        Arrays.fill(head, -1);
        for (int x = n - 1; x >= 1; x--) { next[x] = head[parent[x]]; head[parent[x]] = x; }

        int[] last = new int[26];
        Arrays.fill(last, -1);
        int[] np = parent.clone(), saved = new int[n], order = new int[n];
        int[] it = head.clone(), stack = new int[n];
        int sp = 0, cnt = 0;

        int c0 = s.charAt(0) - 'a';
        saved[0] = last[c0]; last[c0] = 0;
        order[cnt++] = 0; stack[sp++] = 0;

        while (sp > 0) {
            int u = stack[sp - 1], v = it[u];
            if (v != -1) {
                it[u] = next[v];
                int c = s.charAt(v) - 'a';
                saved[v] = last[c];
                if (last[c] != -1) np[v] = last[c];
                last[c] = v;
                order[cnt++] = v;
                stack[sp++] = v;
            } else {
                last[s.charAt(u) - 'a'] = saved[u];
                sp--;
            }
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        for (int i = n - 1; i > 0; i--) ans[np[order[i]]] += ans[order[i]];
        return ans;
    }
}