class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            int n = sb.length();
            if (n > 0 && ok(sb.charAt(n - 1), c)) sb.deleteCharAt(n - 1);
            else sb.append(c);
        }
        return sb.toString();
    }

    private boolean ok(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}