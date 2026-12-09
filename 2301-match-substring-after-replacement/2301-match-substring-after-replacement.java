import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (char[] m : mappings) can[m[0]][m[1]] = true;

        int n = s.length(), m = sub.length();
        char first = sub.charAt(0);

        // Candidate starts: positions where s[i] equals or can replace sub[0]
        List<Integer> starts = new ArrayList<>();
        for (int i = 0; i + m <= n; i++) {
            char t = s.charAt(i);
            if (t == first || can[first][t]) starts.add(i);
        }

        for (int i : starts) {
            boolean ok = true;
            for (int j = 1; j < m; j++) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a != b && !can[a][b]) { ok = false; break; }
            }
            if (ok) return true;
        }
        return false;
    }
}