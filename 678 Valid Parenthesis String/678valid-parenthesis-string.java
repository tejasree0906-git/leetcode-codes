class Solution {
    public boolean checkValidString(String s) {
        // Track the range of possible unmatched '(' counts:
        //   lo = fewest possible unmatched '(' (stars treated as ')' or empty)
        //   hi = most possible unmatched '(' (stars treated as '(')
        int lo = 0;
        int hi = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                // An opening bracket increases both bounds
                lo++;
                hi++;
            } else if (c == ')') {
                // A closing bracket decreases both bounds
                lo--;
                hi--;
            } else {
                // '*' can close a '(' (lo--), act as empty (lo stays),
                // or open a '(' (hi++)
                lo--;
                hi++;
            }

            // Even if every '*' were '(', there are too many ')' so far
            if (hi < 0) {
                return false;
            }

            // The lower bound cannot go below zero, since unmatched ')'
            // can always be absorbed by treating some '*' as empty
            lo = Math.max(lo, 0);
        }

        // Valid only if zero unmatched '(' is achievable
        return lo == 0;
    }
}