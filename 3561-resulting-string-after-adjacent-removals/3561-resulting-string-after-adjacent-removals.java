class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] c = s.toCharArray();
        int[] prev = new int[n], next = new int[n];
        for (int i = 0; i < n; i++) { prev[i] = i - 1; next[i] = i + 1; }

        int head = 0, cur = 0;
        while (cur < n) {
            int nx = next[cur];
            if (nx < n && ok(c[cur], c[nx])) {
                int p = prev[cur], after = next[nx];
                if (p >= 0) next[p] = after; else head = after;
                if (after < n) prev[after] = p;
                cur = (p >= 0) ? p : after;   // step back to re-check
            } else {
                cur = nx;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = head; i < n; i = next[i]) sb.append(c[i]);
        return sb.toString();
    }

    private boolean ok(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}