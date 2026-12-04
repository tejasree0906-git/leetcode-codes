class Solution {
    public int firstMatchingIndex(String s) {
        char[] c = s.toCharArray();
        for (int i = 0, j = c.length - 1; i < c.length; i++, j--)
            if (c[i] == c[j]) return i;
        return -1;
    }
}