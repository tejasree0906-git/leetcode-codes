class Solution {
    public boolean checkValidString(String s) {
        int low = 0;   // minimum possible open '(' count
        int high = 0;  // maximum possible open '(' count

        for (char c : s.toCharArray()) {
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low--;
                high--;
            } else { // '*'
                low--;   // treat as ')'
                high++;  // treat as '('
            }
            if (high < 0) return false; // too many ')' even if all '*' are '('
            if (low < 0) low = 0;       // '*' as empty; low cannot go negative
        }

        return low == 0;
    }
}