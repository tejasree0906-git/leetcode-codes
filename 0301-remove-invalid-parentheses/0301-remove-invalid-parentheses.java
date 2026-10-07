import java.util.*;

class Solution {

    public List<String> removeInvalidParentheses(String s) {
        int[] rem = countMinRemovals(s); // [leftToRemove, rightToRemove]
        Set<String> result = new HashSet<>();
        backtrack(s, 0, 0, rem[0], rem[1], new StringBuilder(), result);
        return new ArrayList<>(result);
    }

    private void backtrack(String s, int start, int balance, int remL, int remR,
                           StringBuilder path, Set<String> result) {
        if (start == s.length()) {
            if (remL == 0 && remR == 0 && balance == 0) result.add(path.toString());
            return;
        }

        char c = s.charAt(start);
        int len = path.length();

        // Option 1: skip this paren if we still owe removals of that type
        if ((c == '(' && remL > 0) || (c == ')' && remR > 0)) {
            backtrack(s, start + 1, balance,
                      c == '(' ? remL - 1 : remL,
                      c == ')' ? remR - 1 : remR,
                      path, result);
        }

        // Option 2: keep the character, tracking balance
        path.append(c);
        if (c != '(' && c != ')') {
            backtrack(s, start + 1, balance, remL, remR, path, result);
        } else if (c == '(') {
            backtrack(s, start + 1, balance + 1, remL, remR, path, result);
        } else if (balance > 0) {
            backtrack(s, start + 1, balance - 1, remL, remR, path, result);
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