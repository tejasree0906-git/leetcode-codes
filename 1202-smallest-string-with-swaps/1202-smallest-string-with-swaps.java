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
            Queue<Integer> q = new ArrayDeque<>();
            q.offer(st); seen[st] = true;
            while (!q.isEmpty()) {
                int u = q.poll(); comp.add(u);
                for (int v : adj[u]) if (!seen[v]) { seen[v] = true; q.offer(v); }
            }
            Collections.sort(comp);
            int[] cnt = new int[26];
            for (int i : comp) cnt[s.charAt(i) - 'a']++;
            int c = 0;
            for (int i : comp) {
                while (cnt[c] == 0) c++;
                r[i] = (char) ('a' + c); cnt[c]--;
            }
        }
        return new String(r);
    }
}