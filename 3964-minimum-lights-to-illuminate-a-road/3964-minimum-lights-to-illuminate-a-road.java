class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n - 1, i + lights[i]) + 1]--;
            }
        }
        int[] cover = new int[n];
        for (int i = 0, active = 0; i < n; i++) {
            active += diff[i];
            cover[i] = active;
        }
        int bulbs = 0;
        for (int i = 0; i < n; ) {
            if (cover[i] == 0) {
                bulbs++;
                i += 3;
            } else {
                i++;
            }
        }
        return bulbs;
    }
}