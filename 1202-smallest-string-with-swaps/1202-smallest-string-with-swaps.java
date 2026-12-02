import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<Integer>[] adj = new List[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        for (List<Integer> e : pairs) { adj[e.get(0)].add(e.get(1)); adj[e.get(1)].add(e.get(0)); }
        boolean[] seen = new boolean[n];
        char[] r = new char[n];
        for (int st = 0; st < n; st++) {
            if (seen[st]) continue;
            List<Integer> comp = new ArrayList<>();
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(st); seen[st] = true;
            while (!stack.isEmpty()) {
                int u = stack.pop(); comp.add(u);
                for (int v : adj[u]) if (!seen[v]) { seen[v] = true; stack.push(v); }
            }
            Collections.sort(comp);
            char[] cs = new char[comp.size()];
            for (int k = 0; k < cs.length; k++) cs[k] = s.charAt(comp.get(k));
            Arrays.sort(cs);
            for (int k = 0; k < cs.length; k++) r[comp.get(k)] = cs[k];
        }
        return new String(r);
    }
}