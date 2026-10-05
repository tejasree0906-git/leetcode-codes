class Solution {
    private int i;

    public int scoreOfParentheses(String s) {
        i = 0;
        return parse(s);
    }

    // Parses a balanced sequence starting at i until its matching ')' or end of string
    private int parse(String s) {
        int score = 0;
        while (i < s.length() && s.charAt(i) == '(') {
            i++; // consume '('
            int inner = parse(s); // score of the inside of this pair
            i++; // consume ')'
            // "()" has inner = 0 → contributes 1; otherwise 2 * inner
            score += (inner == 0) ? 1 : 2 * inner;
        }
        return score;
    }
}