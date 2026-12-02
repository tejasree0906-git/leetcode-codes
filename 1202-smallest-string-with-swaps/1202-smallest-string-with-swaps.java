import java.util.*;

class Solution {
    int[] p;
    int find(int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length(); p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        for (List<Integer> e : pairs) p[find(e.get(0))] = find(e.get(1));
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        char[] r = new char[n];
        for (List<Integer> idx : g.values()) {
            char[] cs = new char[idx.size()];
            for (int k = 0; k < cs.length; k++) cs[k] = s.charAt(idx.get(k));
            Arrays.sort(cs);
            for (int k = 0; k < cs.length; k++) r[idx.get(k)] = cs[k];
        }
        return new String(r);
    }
}