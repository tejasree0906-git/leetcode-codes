import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int scoreOfParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int current = 0; // score of the group currently being built

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(current);  // save the outer score
                current = 0;          // start a new inner group
            } else {
                // a ')' closes a group: "()" gives 1, "(A)" gives 2*A
                current = stack.pop() + Math.max(2 * current, 1);
            }
        }
        return current;
    }
}