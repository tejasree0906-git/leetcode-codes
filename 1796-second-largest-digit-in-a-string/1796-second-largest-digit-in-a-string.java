class Solution {
    public int secondHighest(String s) {
        boolean[] seen = new boolean[10];
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) seen[c - '0'] = true;
        }
        int count = 0;
        for (int d = 9; d >= 0; d--) {
            if (seen[d] && ++count == 2) return d;
        }
        return -1;
    }
}