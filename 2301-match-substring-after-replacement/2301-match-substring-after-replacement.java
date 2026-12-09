class Solution {
    private int idx(char c) {
        if (c >= '0' && c <= '9') return c - '0';             // 0..9
        if (c >= 'A' && c <= 'Z') return 10 + (c - 'A');      // 10..35
        return 36 + (c - 'a');                                // 36..61
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        long[] allowed = new long[62];                         // allowed[old] = bitmask of new chars
        for (int c = 0; c < 128; c++) {
            if (Character.isLetterOrDigit(c) && c < 128) allowed[idx((char) c)] |= 1L << idx((char) c);
        }
        for (char[] m : mappings) allowed[idx(m[0])] |= 1L << idx(m[1]);

        int n = s.length(), m = sub.length();
        int[] sIdx = new int[n], subIdx = new int[m];
        for (int i = 0; i < n; i++) sIdx[i] = idx(s.charAt(i));
        for (int j = 0; j < m; j++) subIdx[j] = idx(sub.charAt(j));

        for (int i = 0; i + m <= n; i++) {
            int j = 0;
            while (j < m && ((allowed[subIdx[j]] >> sIdx[i + j]) & 1L) != 0) j++;
            if (j == m) return true;
        }
        return false;
    }
}