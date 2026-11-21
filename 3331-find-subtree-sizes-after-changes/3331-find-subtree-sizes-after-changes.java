import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<Integer>[] ch = new List[n];
        for (int i = 0; i < n; i++) ch[i] = new ArrayList<>();
        for (int x = 1; x < n; x++) ch[parent[x]].add(x);

        Deque<Integer>[] st = new Deque[26];         // stack of ancestors for each letter
        for (int i = 0; i < 26; i++) st[i] = new ArrayDeque<>();

        int[] np = parent.clone(), order = new int[n], idx = new int[n];
        int cnt = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        while (!stack.isEmpty()) {
            int u = stack.peek(), c = s.charAt(u) - 'a';
            if (idx[u] == 0) {                       // enter
                if (u != 0 && !st[c].isEmpty()) np[u] = st[c].peek();
                st[c].push(u);
                order[cnt++] = u;
            }
            if (idx[u] < ch[u].size()) stack.push(ch[u].get(idx[u]++));
            else { st[c].pop(); stack.pop(); }       // exit
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        for (int i = n - 1; i > 0; i--)              // descendants come later in preorder
            ans[np[order[i]]] += ans[order[i]];
        return ans;
    }
}