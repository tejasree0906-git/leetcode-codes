import java.util.*;

class Solution {

    /**
     * Returns all unique valid strings obtained by removing the minimum
     * number of invalid parentheses from s.
     */
    public List<String> removeInvalidParentheses(String s) {
        List<String> result = new ArrayList<>();
        // Pass 1 scans left-to-right and removes ')' where the prefix goes bad
        dfs(s, 0, 0, new char[]{'(', ')'}, result);
        return result;
    }

    /**
     * @param s           current string
     * @param scanFrom    index where the scan resumes (everything before it is already valid)
     * @param lastRemoved index of the last removal; removals before it would
     *                    produce duplicate strings already generated
     * @param par         par[0] = "open" char, par[1] = "close" char for this pass
     * @param result      collected answers
     */
    private void dfs(String s, int scanFrom, int lastRemoved, char[] par, List<String> result) {
        int balance = 0;

        // Scan the string, tracking how many more closers than openers we have
        for (int i = scanFrom; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == par[0]) balance++;
            else if (c == par[1]) balance--;

            // Prefix is still fine, keep going
            if (balance >= 0) continue;

            // Prefix ending at i has one extra closer. Remove one closer
            // at some index j in [lastRemoved, i]. Skip j if it repeats
            // the previous closer, since that yields the same string.
            for (int j = lastRemoved; j <= i; j++) {
                if (s.charAt(j) == par[1] && (j == lastRemoved || s.charAt(j - 1) != par[1])) {
                    String next = s.substring(0, j) + s.substring(j + 1);
                    dfs(next, i, j, par, result);
                }
            }
            return; // the removals above cover every valid option here
        }

        // No bad prefix found in this direction.
        // Reverse the string and scan again with the roles swapped,
        // so unmatched '(' are handled from the right side.
        String reversed = new StringBuilder(s).reverse().toString();

        if (par[0] == '(') {
            dfs(reversed, 0, 0, new char[]{')', '('}, result);
        } else {
            // Both directions are clean, so the string is valid
            result.add(reversed);
        }
    }
}