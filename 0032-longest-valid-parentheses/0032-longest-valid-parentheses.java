class Solution {
    public int longestValidParentheses(String s) {
        int left = 0, right = 0, maxLen = 0;

        // Left to right: catches valid substrings where ')' is not in excess
        for (char c : s.toCharArray()) {
            if (c == '(') left++;
            else right++;
            if (left == right) maxLen = Math.max(maxLen, 2 * right);
            else if (right > left) left = right = 0; // reset on unmatched ')'
        }

        left = right = 0;
        // Right to left: catches valid substrings where '(' is not in excess
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (c == '(') left++;
            else right++;
            if (left == right) maxLen = Math.max(maxLen, 2 * left);
            else if (left > right) left = right = 0; // reset on unmatched '('
        }
        return maxLen;
    }
}