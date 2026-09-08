class Solution {
    private int start = 0, maxLen = 0;

    public String longestPalindrome(String str) {
        if (str.length() <= 1)
            return str;

        for (int i = 0; i < str.length(); i++) {
            expand(str, i, i);       // odd length
            expand(str, i, i + 1);   // even length
        }

        return str.substring(start, start + maxLen);
    }

    private void expand(String str, int low, int high) {
        while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
            low--;
            high++;
        }
        int len = high - low - 1;
        if (len > maxLen) {
            maxLen = len;
            start = low + 1;
        }
    }
}
