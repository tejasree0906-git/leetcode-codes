import java.util.*;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] L = new int[n + 1];   // L[i] = first free index in t after matching s[0..i-1]
        int[] R = new int[n + 1];   // R[i] = start index in t of the rightmost match of s[i..]
        Arrays.fill(L, Integer.MAX_VALUE);
        Arrays.fill(R, -1);

        L[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) break;
            j++;
            L[i + 1] = j;
        }

        R[n] = m;
        j = m;
        for (int i = n - 1; i >= 0; i--) {
            j--;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            R[i] = j;
        }

        for (int i = 0; i < n; i++) {
            if (L[i] < R[i + 1]) return true;   // a free char exists for position i
        }
        return false;
    }
}