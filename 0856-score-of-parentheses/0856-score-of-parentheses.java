class Solution {
    public int scoreOfParentheses(String s) {
        // ─────────────────────────────────────────────────────────────
        // Idea: every "()" pair contributes 2^depth to the final score,
        // where depth is how many pairs enclose it.
        // ─────────────────────────────────────────────────────────────
        int score = 0;
        int depth = 0;

        for (int i = 0; i < s.length(); i++) {
            // ── Opening bracket: we descend one level deeper ──
            if (s.charAt(i) == '(') {
                depth++;
            }
            // ── Closing bracket: we climb back out one level ──
            else {
                depth--;

                // A "()" pair is exactly when the previous char was '('.
                // Its contribution is 2^depth, computed as a bit shift.
                if (s.charAt(i - 1) == '(') {
                    score += 1 << depth;
                }
            }
        }

        // ── Done: total accumulated score ──
        return score;
    }
}