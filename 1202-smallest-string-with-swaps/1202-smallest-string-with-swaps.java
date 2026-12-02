import java.util.*;

class Solution {
    int[] p, sz;
    int find(int x) { return p[x] == x ? x : (p[x] = find(p[x])); }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length(); p = new int[n]; sz = new int[n];
        for (int i = 0; i < n; i++) { p[i] = i; sz[i] = 1; }
        for (List<Integer> e : pairs) {
            int a = find(e.get(0)), b = find(e.get(1));
            if (a == b) continue;
            if (sz[a] < sz[b]) { int t = a; a = b; b = t; }
            p[b] = a; sz[a] += sz[b];
        }
        PriorityQueue<Character>[] pq = new PriorityQueue[n];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            if (pq[r] == null) pq[r] = new PriorityQueue<>();
            pq[r].offer(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(pq[find(i)].poll());
        return sb.toString();
    }
}