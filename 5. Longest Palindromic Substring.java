class Solution {
    public String longestPalindrome(String str) {
        if (str.length() <= 1)
            return str;

        String LPS = "";

        for (int i = 0; i < str.length(); i++) {
            // Odd length
            int low = i, high = i;
            while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
                low--;
                high++;
            }
            if (high - low - 1 > LPS.length())
                LPS = str.substring(low + 1, high);

            // Even length
            low = i;
            high = i + 1;
            while (low >= 0 && high < str.length() && str.charAt(low) == str.charAt(high)) {
                low--;
                high++;
            }
            if (high - low - 1 > LPS.length())
                LPS = str.substring(low + 1, high);
        }

        return LPS;
    }
}
