import java.util.*;

class Solution {
    private final int[] buttons = {0b111111, 0b101010, 0b010101, 0b001001};
    private final Set<Integer> result = new HashSet<>();
    private final boolean[][] seen = new boolean[64][4];
    private int limit;

    public int flipLights(int n, int presses) {
        limit = (1 << Math.min(n, 6)) - 1;
        dfs(0, Math.min(presses, 3));
        return result.size();
    }

    private void dfs(int state, int left) {
        if (left == 0) {
            result.add(state);
            return;
        }
        if (seen[state][left]) return;
        seen[state][left] = true;

        for (int b : buttons) dfs((state ^ b) & limit, left - 1);
    }
}