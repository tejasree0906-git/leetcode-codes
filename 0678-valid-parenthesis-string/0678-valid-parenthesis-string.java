import java.util.HashMap;
import java.util.Map;

class Solution {
    private String s;
    private int n;
    private Map<String, Boolean> memo = new HashMap<>();

    public boolean checkValidString(String s) {
        this.s = s;
        this.n = s.length();
        return helper(0, 0);
    }

    // open = number of unmatched '(' seen so far
    private boolean helper(int i, int open) {
        if (open < 0) return false;
        if (i == n) return open == 0;

        String key = i + "," + open;
        if (memo.containsKey(key)) return memo.get(key);

        char c = s.charAt(i);
        boolean result;
        if (c == '(') {
            result = helper(i + 1, open + 1);
        } else if (c == ')') {
            result = helper(i + 1, open - 1);
        } else {
            // '*' can be '(', ')', or empty
            result = helper(i + 1, open + 1)
                  || helper(i + 1, open - 1)
                  || helper(i + 1, open);
        }

        memo.put(key, result);
        return result;
    }
}