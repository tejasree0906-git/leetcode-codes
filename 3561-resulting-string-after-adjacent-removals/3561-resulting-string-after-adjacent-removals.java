import java.util.*;

class Solution {
    public String resultingString(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (!st.isEmpty() && ok(st.peek(), c)) st.pop();
            else st.push(c);
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Character> it = st.descendingIterator(); // bottom -> top
        while (it.hasNext()) sb.append(it.next());
        return sb.toString();
    }

    private boolean ok(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}