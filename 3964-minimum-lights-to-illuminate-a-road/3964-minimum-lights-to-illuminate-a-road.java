class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] lit = new boolean[n];

        int right = -1;
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) right = Math.max(right, i + lights[i]);
            if (i <= right) lit[i] = true;
        }

        int left = n;
        for (int i = n - 1; i >= 0; i--) {
            if (lights[i] > 0) left = Math.min(left, i - lights[i]);
            if (i >= left) lit[i] = true;
        }

        int bulbs = 0;
        for (int i = 0; i < n; i++) {
            if (!lit[i]) {
                bulbs++;
                i += 2;
            }
        }
        return bulbs;
    }
}