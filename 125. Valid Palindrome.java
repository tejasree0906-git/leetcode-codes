class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        s = s.toLowerCase(); // normalize case so 'A' == 'a'

        // build a cleaned string with only letters/digits
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
                
            }
        }
        int left = 0;
        int right = sb.length() - 1;

        // two-pointer check: compare from outside in
        while (left < right) {
            if (sb.charAt(left) != sb.charAt(right)) {
                return false; // mismatch found, not a palindrome
            }
            left++;
            right--;
        }
        return true; // all characters matched
    }
}
