class Solution {
    public String longestPalindrome(String str) {
        if (str.length() <= 1)
            return str;

        int resStart = 0, resEnd = 0;

        for (int i = 0; i < str.length(); i++) {
            int[] odd = expand(str, i, i);
            if (odd[1] - odd[0] > resEnd - resStart) {
                resStart = odd[0];
                resEnd = odd[1];
            }

            int[] even = expand(str, i, i + 1);
            if (even[1] - even[0] > resEnd - resStart) {
                resStart = even[0];
                resEnd = even[1];
            }
        }

        return str.substring(resStart, resEnd + 1);
    }

    private int[] expand(String str, int low, int high) {
        while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
            low--;
            high++;
        }
        return new int[]{low + 1, high - 1};
    }
}
