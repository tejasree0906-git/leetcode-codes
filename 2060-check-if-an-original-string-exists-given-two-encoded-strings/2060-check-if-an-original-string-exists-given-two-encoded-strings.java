import java.util.*;

class Solution {
    private String s1, s2;
    private int n, m;
    private Map<Long, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1; this.s2 = s2;
        n = s1.length(); m = s2.length();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        long key = ((long) i * 41 + j) * 4000 + (diff + 2000);
        Boolean cached = memo.get(key);
        if (cached != null) return cached;

        boolean res = false;
        if (diff == 0) {
            if (i < n && Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, num)) { res = true; break; }
                }
            }
            if (!res && j < m && Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, -num)) { res = true; break; }
                }
            }
            if (!res && i < n && j < m && Character.isLetter(s1.charAt(i))
                    && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {                       // s1 ahead -> advance s2
            if (j < m) {
                if (Character.isDigit(s2.charAt(j))) {
                    int num = 0;
                    for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                        num = num * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - num)) { res = true; break; }
                    }
                } else {
                    res = dfs(i, j + 1, diff - 1);
                }
            }
        } else {                                     // s2 ahead -> advance s1
            if (i < n) {
                if (Character.isDigit(s1.charAt(i))) {
                    int num = 0;
                    for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                        num = num * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + num)) { res = true; break; }
                    }
                } else {
                    res = dfs(i + 1, j, diff + 1);
                }
            }
        }
        memo.put(key, res);
        return res;
    }
}