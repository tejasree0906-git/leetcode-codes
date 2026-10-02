class Solution {

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        // ===========================================================
        // Build combinations using backtracking, starting with
        // an empty StringBuilder and zero open/close brackets used.
        // ===========================================================
        backtrack(result, new StringBuilder(), 0, 0, n);

        return result;
    }

    /**
     * Recursively builds valid parentheses combinations.
     *
     * @param result the list collecting all valid combinations
     * @param current the combination being built so far
     * @param open    count of '(' used so far
     * @param close   count of ')' used so far
     * @param n       total pairs of parentheses required
     */
    private void backtrack(List<String> result, StringBuilder current, int open, int close, int n) {

        // -----------------------------------------------------------
        // Base case: once we've placed 2n characters, the
        // combination is complete and guaranteed to be valid
        // (because of the pruning rules below), so record it.
        // -----------------------------------------------------------
        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }

        // -----------------------------------------------------------
        // Choice 1: Add an opening bracket '('
        // Allowed only if we haven't used all n opening brackets yet.
        // -----------------------------------------------------------
        if (open < n) {
            current.append('(');                          // choose
            backtrack(result, current, open + 1, close, n); // explore
            current.deleteCharAt(current.length() - 1);     // un-choose (backtrack)
        }

        // -----------------------------------------------------------
        // Choice 2: Add a closing bracket ')'
        // Allowed only if there are unmatched '(' to close,
        // i.e., close count must stay less than open count.
        // This is what guarantees validity at every step.
        // -----------------------------------------------------------
        if (close < open) {
            current.append(')');                           // choose
            backtrack(result, current, open, close + 1, n); // explore
            current.deleteCharAt(current.length() - 1);     // un-choose (backtrack)
        }
    }
}