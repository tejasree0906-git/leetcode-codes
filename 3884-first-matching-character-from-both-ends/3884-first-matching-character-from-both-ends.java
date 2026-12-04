class Solution {
    public int firstMatchingIndex(String s) {
        return go(s, 0);
    }

    private int go(String s, int i) {
        if (i == s.length()) return -1;
        return s.charAt(i) == s.charAt(s.length() - i - 1) ? i : go(s, i + 1);
    }
}