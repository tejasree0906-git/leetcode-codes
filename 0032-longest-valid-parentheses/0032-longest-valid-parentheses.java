import java.util.*;

class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();
        boolean[] matched = new boolean[n];
        Deque<Integer> open = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                open.push(i);
            } else if (!open.isEmpty()) {
                matched[open.pop()] = true;
                matched[i] = true;
            }
        }

        // Find the longest contiguous run of matched positions
        int maxLen = 0, run = 0;
        for (boolean m : matched) {
            if (m) {
                run++;
                maxLen = Math.max(maxLen, run);
            } else {
                run = 0;
            }
        }
        return maxLen;
    }
}