import java.util.*;

class Solution {
    int[] p;
    int find(int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length(); p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        for (List<Integer> e : pairs) p[find(e.get(0))] = find(e.get(1));

        long[] a = new long[n];                                  // key = (root, letter)
        for (int i = 0; i < n; i++) a[i] = ((long) find(i) << 5) | (s.charAt(i) - 'a');
        long[] sorted = a.clone();
        Arrays.sort(sorted);                                     // grouped by root, letters ascending

        int[] pos = new int[n];
        Arrays.fill(pos, -1);
        for (int k = 0; k < n; k++) { int r = (int) (sorted[k] >> 5); if (pos[r] == -1) pos[r] = k; }

        char[] res = new char[n];
        for (int i = 0; i < n; i++) {                            // ascending i -> next smallest letter of its group
            int r = (int) (a[i] >> 5);
            res[i] = (char) ('a' + (sorted[pos[r]++] & 31));
        }
        return new String(res);
    }
}