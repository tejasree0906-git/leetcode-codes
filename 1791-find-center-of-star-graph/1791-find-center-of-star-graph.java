class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int[] edge : edges) {
            for (int node : edge) {
                if (freq.merge(node, 1, Integer::sum) > 1) {
                    return node;
                }
            }
        }
        return -1;
    }
}