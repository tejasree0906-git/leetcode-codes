class Solution {
    private int i = 0;

    public int maxDepth(String s) {
        i = 0;
        return helper(s);
    }

    private int helper(String s) {
        int max = 0;
        while (i < s.length()) {
            char c = s.charAt(i++);
            if (c == '(') max = Math.max(max, 1 + helper(s));
            else if (c == ')') return max;
        }
        return max;
    }
}