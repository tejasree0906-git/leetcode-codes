import java.util.Arrays;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] far = new int[n];
        Arrays.fill(far, -1);
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                far[start] = Math.max(far[start], i + lights[i]);
            }
        }
        int bulbs = 0, reach = -1, addedReach = -1;
        for (int i = 0; i < n; i++) {
            reach = Math.max(reach, far[i]);
            if (i > reach && i > addedReach) {
                bulbs++;
                addedReach = i + 2;
            }
        }
        return bulbs;
    }
}