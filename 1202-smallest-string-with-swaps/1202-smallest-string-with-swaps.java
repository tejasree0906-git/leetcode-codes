import java.util.*;

class Solution {
    int[] p;
    int find(int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length(); p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        for (List<Integer> e : pairs) p[find(e.get(0))] = find(e.get(1));

        int[] root = new int[n], start = new int[n + 1];
        for (int i = 0; i < n; i++) { root[i] = find(i); start[root[i] + 1]++; }
        for (int i = 0; i < n; i++) start[i + 1] += start[i];
        int[] fill = start.clone(), idx = new int[n];
        for (int i = 0; i < n; i++) idx[fill[root[i]]++] = i;   // each group's indices, ascending

        int[] ptr = start.clone();
        int[] head = new int[26], nxt = new int[n];
        Arrays.fill(head, -1);
        for (int i = n - 1; i >= 0; i--) { int c = s.charAt(i) - 'a'; nxt[i] = head[c]; head[c] = i; }

        char[] r = new char[n];
        for (int c = 0; c < 26; c++)                            // smallest letter -> smallest free index
            for (int i = head[c]; i != -1; i = nxt[i]) r[idx[ptr[root[i]]++]] = (char) ('a' + c);
        return new String(r);
    }
}