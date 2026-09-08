class Solution {
    public String longestPalindrome(String s) {
        int low, high;
        String result = "";
        String palindrome;

        // If string is empty or single character, it's already a palindrome
        if (s.length() <= 1) {
            return s;
        }

        for (int i = 0; i < s.length(); i++) {

            // ============================================
            // ODD LENGTH PALINDROME
            // Center is a single character at index i
            // Example: "aba" -> center is 'b'
            // ============================================
            low = i;
            high = i;

            // Expand outward while characters on both sides match
            while (low >= 0 && high < s.length() && s.charAt(low) == s.charAt(high)) {
                low--;
                high++;
            }

            // Extract the palindrome found (low+1 to high-1, but substring's
            // end index is exclusive, so we use 'high' directly)
            palindrome = s.substring(low + 1, high);

            // Update result if this palindrome is longer than the current best
            if (palindrome.length() > result.length()) {
                result = palindrome;
            }


            // ============================================
            // EVEN LENGTH PALINDROME
            // Center is between two characters: index i-1 and i
            // Example: "abba" -> center is between 'b' and 'b'
            // ============================================
            low = i - 1;
            high = i;

            // Expand outward while characters on both sides match
            while (low >= 0 && high < s.length() && s.charAt(low) == s.charAt(high)) {
                low--;
                high++;
            }

            // Extract the palindrome found
            palindrome = s.substring(low + 1, high);

            // Update result if this palindrome is longer than the current best
            if (palindrome.length() > result.length()) {
                result = palindrome;
            }
        }

        // Return the longest palindromic substring found
        return result;
    }
}
