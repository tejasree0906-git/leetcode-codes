class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int total = 0;
        for (int k = 0; k < words.length; k++) {
            total += words[k].length();
            if (total == n) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j <= k; j++) sb.append(words[j]);
                return sb.toString().equals(s);
            }
            if (total > n) return false;
        }
        return false;
    }
}