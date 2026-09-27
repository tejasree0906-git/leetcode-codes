class Solution {
    private int index = 0;
    private String s;

    public String reverseParentheses(String s) {
        this.s = s;
        this.index = 0;
        return solve(false); // top level: do not reverse
    }

    private String solve(boolean reverse) {
        StringBuilder sb = new StringBuilder();

        while (index < s.length() && s.charAt(index) != ')') {
            char c = s.charAt(index);
            if (c == '(') {
                index++;              // skip '('
                String inner = solve(true); // nested call: must reverse
                sb.append(inner);
                index++;              // skip ')'
            } else {
                sb.append(c);
                index++;
            }
        }

        if (reverse) {
            sb.reverse();
        }
        return sb.toString();
    }
}