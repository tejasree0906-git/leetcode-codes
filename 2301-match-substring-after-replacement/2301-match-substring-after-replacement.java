import java.util.BitSet;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (char[] m : mappings) can[m[0]][m[1]] = true;

        int n = s.length(), m = sub.length();
        int starts = n - m + 1;

        BitSet[] okPos = new BitSet[128];                     // okPos[c] = positions in s that can stand for c
        BitSet cur = new BitSet(starts);
        cur.set(0, starts);                                   // all start positions are candidates

        for (int j = 0; j < m; j++) {
            char c = sub.charAt(j);
            if (okPos[c] == null) {
                BitSet bs = new BitSet(n);
                for (int k = 0; k < n; k++) {
                    char t = s.charAt(k);
                    if (t == c || can[c][t]) bs.set(k);
                }
                okPos[c] = bs;
            }
            cur.and(okPos[c].get(j, j + starts));             // shift by j, keep window of size 'starts'
            if (cur.isEmpty()) return false;
        }
        return !cur.isEmpty();
    }
}