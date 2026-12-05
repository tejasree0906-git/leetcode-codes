class Solution {
    public String resultingString(String s) {
        char[] st = new char[s.length()];
        int top = 0;
        for (char c : s.toCharArray()) {
            if (top > 0 && ok(st[top - 1], c)) top--;
            else st[top++] = c;
        }
        return new String(st, 0, top);
    }

    private boolean ok(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}