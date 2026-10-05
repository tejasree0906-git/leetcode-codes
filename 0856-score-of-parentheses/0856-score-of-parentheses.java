class Solution {
    public int scoreOfParentheses(String s) {
        int score = 0;
        int balance = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {
            balance += (s.charAt(i) == '(') ? 1 : -1;
            if (balance == 0) {
                // s[start..i] is a top-level balanced block
                if (i - start == 1) {
                    score += 1;                             // it is "()"
                } else {
                    score += 2 * scoreOfParentheses(s.substring(start + 1, i)); // it is "(A)"
                }
                start = i + 1;
            }
        }
        return score;
    }
}