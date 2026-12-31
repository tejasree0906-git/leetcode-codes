class Solution {
    public int findCenter(int[][] edges) {
        Set<Integer> seen = new HashSet<>();

        for (int[] edge : edges) {
            for (int node : edge) {
                if (!seen.add(node)) {
                    return node;
                }
            }
        }
        return -1;
    }
}