class Solution {
    // Shared pointer into the string; advances as characters are consumed
    // across all recursive calls.
    private int i = 0;

    public int maxDepth(String s) {
        i = 0;              // reset so the method is safe to call repeatedly
        return helper(s);
    }

    // Processes characters until it hits the ')' that closes the current level
    // (or the end of the string). Returns the max depth found inside this level.
    private int helper(String s) {
        int max = 0;        // deepest nesting seen at this level

        while (i < s.length()) {
            char c = s.charAt(i++);   // read current char, then move pointer forward

            if (c == '(') {
                // Opening bracket: descend one level.
                // The inner call returns the depth inside this pair,
                // so add 1 for the bracket we just opened.
                max = Math.max(max, 1 + helper(s));
            } else if (c == ')') {
                // Closing bracket: this level is finished,
                // return control to the caller (the enclosing level).
                return max;
            }
            // Digits and operators (+ - * /) are ignored.
        }

        // Reached end of string: top level (depth 0) is done.
        return max;
    }
}