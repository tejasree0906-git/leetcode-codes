class Solution {
    public String resultingString(String s) {
        char[] a = s.toCharArray();
        int w = 0;
        for (int r = 0; r < a.length; r++) {
            if (w > 0 && ok(a[w - 1], a[r])) w--;
            else a[w++] = a[r];
        }
        return new String(a, 0, w);
    }

    private boolean ok(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}