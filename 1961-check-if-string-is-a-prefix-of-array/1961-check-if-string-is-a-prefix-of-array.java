class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for (String w : words) {
            if (i + w.length() > s.length()) return false;
            if (!s.substring(i, i + w.length()).equals(w)) return false;
            i += w.length();
            if (i == s.length()) return true;
        }
        return false;
    }
}