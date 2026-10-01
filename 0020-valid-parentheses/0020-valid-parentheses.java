class Solution {
    public boolean isValid(String s) {
        // Odd-length strings can never be balanced — quick exit
        if (s.length() % 2 != 0) return false;

        // Array-based stack avoids Deque object overhead — fastest approach
        char[] stack = new char[s.length()];
        int top = -1;

        for (char c : s.toCharArray()) {
            // Opening bracket: push its matching closing bracket onto the stack
            if (c == '(') {
                stack[++top] = ')';
            } else if (c == '[') {
                stack[++top] = ']';
            } else if (c == '{') {
                stack[++top] = '}';
            } else {
                // Closing bracket: must match the top of the stack
                // Empty stack means there's nothing to close against
                if (top == -1 || stack[top--] != c) return false;
            }
        }

        // Valid only if every opened bracket was properly closed
        return top == -1;
    }
}