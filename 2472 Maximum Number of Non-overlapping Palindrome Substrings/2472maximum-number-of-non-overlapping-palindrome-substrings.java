class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        
        // dp[i] = max number of non-overlapping valid palindromic substrings
        // that can be selected from s[0..i-1] (the first i characters)
        int[] dp = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            // Option 1: don't use position i-1 as the end of a new substring,
            // just carry forward the best result from the previous position
            dp[i] = dp[i - 1];
            
            // Option 2: try a palindrome of length exactly k ending at index i-1
            int start1 = i - k;
            if (start1 >= 0 && isPalindrome(s, start1, i - 1)) {
                // If s[start1..i-1] is a palindrome of length k,
                // we can take it plus the best answer up to start1
                dp[i] = Math.max(dp[i], dp[start1] + 1);
            }
            
            // Option 3: try a palindrome of length exactly k+1 ending at index i-1
            // (checking both k and k+1 is sufficient: any longer valid palindrome
            // can be "shrunk" from both ends to a length-k or length-(k+1) palindrome
            // starting at a later index, which never gives a worse dp value since
            // dp[] is non-decreasing)
            int start2 = i - k - 1;
            if (start2 >= 0 && isPalindrome(s, start2, i - 1)) {
                dp[i] = Math.max(dp[i], dp[start2] + 1);
            }
        }
        
        // dp[n] holds the answer for the entire string
        return dp[n];
    }
    
    // Checks whether s[left..right] (inclusive) is a palindrome
    // Runs in O(right - left) time using two pointers
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}