class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 1; i < sb.length(); i += 2) {
            sb.setCharAt(i, shift(sb.charAt(i - 1), sb.charAt(i) - '0'));
        }
        return sb.toString();
    }

    private char shift(char c, int x) {
        return (char) (c + x);
    }
}