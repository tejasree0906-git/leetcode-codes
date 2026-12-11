class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[] cnt = new int[26];
        for (int i = 0; i < m; i++) cnt[t.charAt(i) - 'a']++;
        int[][] pos = new int[26][];
        for (int c = 0; c < 26; c++) pos[c] = new int[cnt[c]];
        int[] fill = new int[26];
        for (int i = 0; i < m; i++) {
            int c = t.charAt(i) - 'a';
            pos[c][fill[c]++] = i;
        }

        final int INF = m + 1;
        int f0 = 0, f1 = INF;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int n0 = adv(pos[c], f0, INF);
            int keep = adv(pos[c], f1, INF);
            int replace = (f0 < m) ? f0 + 1 : INF;

            f0 = n0;
            f1 = Math.min(keep, replace);
            if (f0 == INF && f1 == INF) return false;
        }
        return f0 <= m || f1 <= m;
    }

    // smallest index >= p in arr, plus 1; INF if none
    private int adv(int[] arr, int p, int INF) {
        if (p >= INF) return INF;
        int lo = 0, hi = arr.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (arr[mid] >= p) hi = mid;
            else lo = mid + 1;
        }
        return lo == arr.length ? INF : arr[lo] + 1;
    }
}