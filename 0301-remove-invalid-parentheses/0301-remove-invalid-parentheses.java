import java.util.*;

class Solution {

    public List<String> removeInvalidParentheses(String s) {
        int[] rem = countMinRemovals(s); // [leftToRemove, rightToRemove]
        Set<String> result = new HashSet<>();
        dfs(s, 0, 0, 0, rem[0], rem[1], new StringBuilder(), result);
        return new ArrayList<>(result);
    }

    private void dfs(String s, int idx, int openCount, int closeCount,
                     int remL, int remR, StringBuilder path, Set<String> result) {
        if (idx == s.length()) {
            if (remL == 0 && remR == 0) result.add(path.toString());
            return;
        }

        char c = s.charAt(idx);
        int len = path.length();

        // Option 1: remove the current parenthesis if we still owe removals
        if (c == '(' && remL > 0) {
            dfs(s, idx + 1, openCount, closeCount, remL - 1, remR, path, result);
        } else if (c == ')' && remR > 0) {
            dfs(s, idx + 1, openCount, closeCount, remL, remR - 1, path, result);
        }

        // Option 2: keep the current character
        path.append(c);
        if (c != '(' && c != ')') {
            dfs(s, idx + 1, openCount, closeCount, remL, remR, path, result);
        } else if (c == '(') {
            dfs(s, idx + 1, openCount + 1, closeCount, remL, remR, path, result);
        } else if (closeCount < openCount) {
            dfs(s, idx + 1, openCount, closeCount + 1, remL, remR, path, result);
        }
        path.setLength(len); // backtrack
    }

    /** Number of '(' and ')' that must be removed to make s balanced. */
    private int[] countMinRemovals(String s) {
        int left = 0, right = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') left++;
            else if (c == ')') {
                if (left > 0) left--;
                else right++;
            }
        }
        return new int[]{left, right};
    }
}