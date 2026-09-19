class Solution {
    /**
     * Determines whether a circle and an axis-aligned rectangle overlap.
     *
     * Strategy:
     * 1. Find the point on the rectangle that is CLOSEST to the circle's center.
     *    - This is done by "clamping" the circle's center coordinates to lie
     *      within the rectangle's boundaries.
     * 2. Measure the (squared) distance from the circle's center to that closest point.
     * 3. If that distance is <= radius^2, the circle and rectangle overlap.
     *
     * Time Complexity : O(1) — constant-time arithmetic, no loops.
     * Space Complexity: O(1) — no extra data structures used.
     */
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {

        // ------------------------------------------------------------------
        // STEP 1: Find the closest X-coordinate on the rectangle to xCenter
        // ------------------------------------------------------------------
        // If xCenter is left of the rectangle  -> clamp to x1 (left edge)
        // If xCenter is right of the rectangle -> clamp to x2 (right edge)
        // If xCenter is already inside          -> stays as xCenter
        int closestX = Math.max(x1, Math.min(xCenter, x2));

        // ------------------------------------------------------------------
        // STEP 2: Find the closest Y-coordinate on the rectangle to yCenter
        // ------------------------------------------------------------------
        // Same clamping logic, applied to the Y-axis
        int closestY = Math.max(y1, Math.min(yCenter, y2));

        // ------------------------------------------------------------------
        // STEP 3: Compute the distance vector from the circle's center
        //         to the closest point found above
        // ------------------------------------------------------------------
        // Using 'long' to safely avoid integer overflow when squaring
        long dx = xCenter - closestX;
        long dy = yCenter - closestY;

        // ------------------------------------------------------------------
        // STEP 4: Compare squared distance with squared radius
        // ------------------------------------------------------------------
        // Avoids floating-point sqrt() for both speed and precision safety.
        // Overlap occurs if the closest point lies within (or on) the circle.
        return dx * dx + dy * dy <= (long) radius * radius;
    }
}