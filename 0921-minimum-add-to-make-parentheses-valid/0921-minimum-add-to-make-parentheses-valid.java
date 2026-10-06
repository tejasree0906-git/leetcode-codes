// Version 1: Greedy scan with two counters
class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;   // unmatched '(' seen so far
        int added = 0;  // parentheses we must insert

        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else if (open > 0) {
                open--;          // ')' matches a pending '('
            } else {
                added++;         // ')' with nothing to match: insert a '('
            }
        }
        return added + open;     // leftover '(' each need a ')'
    }
}