import java.util.*;

class Solution {
    private Set<Integer>[][] memo;
    private char[][] grid;
    private int m, n;

    @SuppressWarnings("unchecked")
    public boolean hasValidPath(char[][] grid) {
        this.grid = grid;
        m = grid.length; n = grid[0].length;
        if ((m + n) % 2 == 0) return false;
        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') return false;

        memo = new HashSet[m][n];
        return solve(m - 1, n - 1).contains(0);
    }

    private Set<Integer> solve(int i, int j) {
        if (memo[i][j] != null) return memo[i][j];
        int delta = grid[i][j] == '(' ? 1 : -1;
        Set<Integer> s = new HashSet<>();

        if (i == 0 && j == 0) {
            s.add(delta); // delta is +1 here, guaranteed by the earlier check
        } else {
            if (i > 0) for (int b : solve(i - 1, j)) { int nb = b + delta; if (nb >= 0) s.add(nb); }
            if (j > 0) for (int b : solve(i, j - 1)) { int nb = b + delta; if (nb >= 0) s.add(nb); }
        }
        memo[i][j] = s;
        return s;
    }
}