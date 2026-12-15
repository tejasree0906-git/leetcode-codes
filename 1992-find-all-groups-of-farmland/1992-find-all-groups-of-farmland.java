import java.util.*;

class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        parent = new int[m * n];
        for (int i = 0; i < m * n; i++) parent[i] = i;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0) continue;
                if (i + 1 < m && land[i + 1][j] == 1) union(i * n + j, (i + 1) * n + j);
                if (j + 1 < n && land[i][j + 1] == 1) union(i * n + j, i * n + j + 1);
            }
        }

        Map<Integer, int[]> boxes = new HashMap<>();   // root -> {r1, c1, r2, c2}
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0) continue;
                int root = find(i * n + j);
                int[] b = boxes.get(root);
                if (b == null) boxes.put(root, new int[]{i, j, i, j});
                else {
                    b[0] = Math.min(b[0], i); b[1] = Math.min(b[1], j);
                    b[2] = Math.max(b[2], i); b[3] = Math.max(b[3], j);
                }
            }
        }
        return boxes.values().toArray(new int[0][]);
    }
}