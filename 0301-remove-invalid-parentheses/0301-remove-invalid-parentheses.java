import java.util.*;

class Solution {

    public List<String> removeInvalidParentheses(String s) {
        List<String> result = new ArrayList<>();
        Set<String> current = new HashSet<>();
        current.add(s);

        while (true) {
            for (String str : current) {
                if (isValid(str)) result.add(str);
            }
            if (!result.isEmpty()) return result;

            // Build the next level: every string with one paren removed
            Set<String> next = new HashSet<>();
            for (String str : current) {
                for (int i = 0; i < str.length(); i++) {
                    char c = str.charAt(i);
                    if (c == '(' || c == ')') {
                        next.add(str.substring(0, i) + str.substring(i + 1));
                    }
                }
            }
            current = next;
        }
    }

    private boolean isValid(String s) {
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') balance++;
            else if (c == ')') {
                if (balance == 0) return false;
                balance--;
            }
        }
        return balance == 0;
    }
}