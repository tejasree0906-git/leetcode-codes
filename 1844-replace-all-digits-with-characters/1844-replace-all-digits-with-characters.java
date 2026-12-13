class Solution {
    public String replaceDigits(String s) {
        return helper(s, 0);
    }

    private String helper(String s, int i) {
        if (i >= s.length()) return "";
        if (i + 1 >= s.length()) return String.valueOf(s.charAt(i));
        char c = s.charAt(i);
        char shifted = (char) (c + (s.charAt(i + 1) - '0'));
        return "" + c + shifted + helper(s, i + 2);
    }
}