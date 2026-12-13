class Solution {
    public String replaceDigits(String s) {
        String alpha = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i += 2) {
            char c = s.charAt(i);
            sb.append(c);
            if (i + 1 < s.length()) {
                sb.append(alpha.charAt(alpha.indexOf(c) + (s.charAt(i + 1) - '0')));
            }
        }
        return sb.toString();
    }
}