class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int m = words.length;
        int[] prefix = new int[m];
        int sum = 0;
        for (int j = 0; j < m; j++) {
            sum += words[j].length();
            prefix[j] = sum;
        }

        int k = -1;
        for (int j = 0; j < m; j++) {
            if (prefix[j] == s.length()) {
                k = j + 1;
                break;
            }
        }
        if (k == -1) return false;

        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < k; j++) sb.append(words[j]);
        return sb.toString().equals(s);
    }
}