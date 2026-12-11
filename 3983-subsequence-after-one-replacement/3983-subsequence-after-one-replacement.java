import java.util.*;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] R = new int[n + 1];
        Arrays.fill(R, -1);
        R[n] = m;

        int j = m;
        for (int i = n - 1; i >= 0; i--) {
            j--;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            R[i] = j;
        }

        j = 0; // acts as L[i]
        for (int i = 0; i < n; i++) {
            if (j < R[i + 1]) return true;
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) return false;
            j++;
        }
        return false;
    }
}