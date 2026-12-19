class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder built = new StringBuilder();
        for (String w : words) {
            built.append(w);
            if (built.length() > s.length()) return false;
            if (built.length() == s.length()) return built.toString().equals(s);
        }
        return false;
    }
}
