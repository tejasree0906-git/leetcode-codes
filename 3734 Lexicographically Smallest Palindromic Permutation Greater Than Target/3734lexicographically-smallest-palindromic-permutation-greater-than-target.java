class Solution {
    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();
        int[] cnt = new int[26];
        for (int i = 0; i < n; i++) cnt[s.charAt(i) - 'a']++;

        int oddChar = -1, oddCount = 0;
        for (int i = 0; i < 26; i++) {
            if ((cnt[i] & 1) == 1) { oddCount++; oddChar = i; }
        }
        if ((n % 2 == 0 && oddCount != 0) || (n % 2 == 1 && oddCount != 1)) return "";

        int half = n / 2;
        int[] halfCnt = new int[26];
        for (int i = 0; i < 26; i++) halfCnt[i] = cnt[i] / 2;
        char center = (n % 2 == 1) ? (char) ('a' + oddChar) : 0;

        char[] t = target.toCharArray();
        int[] cur = halfCnt.clone();

        boolean exactPossible = true;
        int bestI = -1, bestC = -1;
        int[] bestRem = null;

        for (int i = 0; i < half; i++) {
            int ti = t[i] - 'a';
            for (int c = ti + 1; c < 26; c++) {
                if (cur[c] > 0) {
                    bestI = i; bestC = c;
                    int[] rem = cur.clone();
                    rem[c]--;
                    bestRem = rem;
                    break;
                }
            }
            if (cur[ti] == 0) { exactPossible = false; break; }
            cur[ti]--;
        }

        // Case B: H equals target's first half exactly
        if (exactPossible) {
            StringBuilder sb = new StringBuilder(n);
            sb.append(t, 0, half);
            if (center != 0) sb.append(center);
            for (int i = half - 1; i >= 0; i--) sb.append(t[i]);
            String candidate = sb.toString();
            if (candidate.compareTo(target) > 0) return candidate;
        }

        // Case A: smallest H strictly greater than target's first half
        if (bestI != -1) {
            StringBuilder h = new StringBuilder(half);
            h.append(t, 0, bestI);
            h.append((char) ('a' + bestC));
            for (int c = 0; c < 26; c++)
                for (int k = 0; k < bestRem[c]; k++) h.append((char) ('a' + c));

            StringBuilder sb = new StringBuilder(n);
            sb.append(h);
            if (center != 0) sb.append(center);
            sb.append(h.reverse());
            return sb.toString();
        }

        return "";
    }
}