class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();
        char[][] grid = new char[m][n];
        for (int i = 0; i < m; i++) grid[i] = classroom[i].toCharArray();

        int sr = -1, sc = -1;
        List<int[]> litterCells = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 'S') { sr = i; sc = j; }
                else if (grid[i][j] == 'L') litterCells.add(new int[]{i, j});
            }
        }

        int L = litterCells.size();
        int fullMask = (1 << L) - 1;
        if (L == 0) return 0;

        int[][] litterBit = new int[m][n];
        for (int[] row : litterBit) Arrays.fill(row, -1);
        for (int i = 0; i < L; i++) {
            int[] pos = litterCells.get(i);
            litterBit[pos[0]][pos[1]] = i;
        }

        int maskCount = 1 << L;
        int eCount = energy + 1;
        boolean[][][][] visited = new boolean[m][n][maskCount][eCount];

        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{sr, sc, 0, energy});
        visited[sr][sc][0][energy] = true;

        int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            moves++;
            for (int s = 0; s < size; s++) {
                int[] cur = queue.poll();
                int r = cur[0], c = cur[1], mask = cur[2], e = cur[3];
                if (e == 0) continue; // dead end

                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d], nc = c + dc[d];
                    if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                    if (grid[nr][nc] == 'X') continue;

                    int ne = e - 1;
                    int nmask = mask;
                    if (grid[nr][nc] == 'L') {
                        nmask = mask | (1 << litterBit[nr][nc]);
                    } else if (grid[nr][nc] == 'R') {
                        ne = energy; // reset to full
                    }

                    if (visited[nr][nc][nmask][ne]) continue;
                    visited[nr][nc][nmask][ne] = true;

                    if (nmask == fullMask) return moves;
                    queue.add(new int[]{nr, nc, nmask, ne});
                }
            }
        }
        return -1;
    }
}