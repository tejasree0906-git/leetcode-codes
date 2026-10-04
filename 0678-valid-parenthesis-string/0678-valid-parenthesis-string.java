import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean checkValidString(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        Deque<Integer> stars = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open.push(i);
            } else if (c == '*') {
                stars.push(i);
            } else { // ')'
                if (!open.isEmpty()) {
                    open.pop();
                } else if (!stars.isEmpty()) {
                    stars.pop();
                } else {
                    return false;
                }
            }
        }

        // Match remaining '(' with '*' that appear after them
        while (!open.isEmpty() && !stars.isEmpty()) {
            if (open.peek() > stars.peek()) {
                return false; // '(' has no '*' after it to close it
            }
            open.pop();
            stars.pop();
        }

        return open.isEmpty();
    }
}