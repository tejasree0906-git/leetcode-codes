import java.util.*;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        List<int[]> ranges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                ranges.add(new int[]{
                    Math.max(0, i - lights[i]),
                    Math.min(n - 1, i + lights[i])
                });
            }
        }
        ranges.sort(Comparator.comparingInt(r -> r[0]));

        int bulbs = 0, next = 0;
        for (int[] r : ranges) {
            if (r[0] > next) bulbs += (r[0] - next + 2) / 3;
            next = Math.max(next, r[1] + 1);
        }
        return bulbs + (n - next + 2) / 3;
    }
}