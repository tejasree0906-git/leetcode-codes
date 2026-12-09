class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[] ok = new boolean[128 * 128];
        for (char[] m : mappings) ok[(m[0] << 7) | m[1]] = true;
        for (int c = 0; c < 128; c++) ok[(c << 7) | c] = true;     // same char always matches

        char[] a = s.toCharArray(), b = sub.toCharArray();
        for (int i = 0; i + b.length <= a.length; i++) {
            if (matchesAt(a, b, i, ok)) return true;
        }
        return false;
    }

    private boolean matchesAt(char[] s, char[] sub, int start, boolean[] ok) {
        for (int j = 0; j < sub.length; j++) {
            if (!ok[(sub[j] << 7) | s[start + j]]) return false;
        }
        return true;
    }
}