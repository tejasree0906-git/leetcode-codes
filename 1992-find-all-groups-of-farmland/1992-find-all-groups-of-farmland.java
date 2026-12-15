import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1
                        && (i == m - 1 || land[i + 1][j] == 0)
                        && (j == n - 1 || land[i][j + 1] == 0)) {
                    int r = i, c = j;
                    while (r - 1 >= 0 && land[r - 1][j] == 1) r--;
                    while (c - 1 >= 0 && land[i][c - 1] == 1) c--;
                    res.add(new int[]{r, c, i, j});
                }
            }
        }
        return res.toArray(new int[0][]);
    }
}