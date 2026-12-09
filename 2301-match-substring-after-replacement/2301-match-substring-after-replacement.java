import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] m : mappings) {
            map.computeIfAbsent(m[0], k -> new HashSet<>()).add(m[1]);
        }

        int n = s.length(), m = sub.length();
        for (int i = 0; i + m <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < m && ok; j++) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a == b) continue;
                Set<Character> set = map.get(a);
                if (set == null || !set.contains(b)) ok = false;
            }
            if (ok) return true;
        }
        return false;
    }
}