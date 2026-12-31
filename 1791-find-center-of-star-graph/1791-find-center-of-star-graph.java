class Solution {
    public int findCenter(int[][] edges) {
        long n = edges.length + 1;
        long sum = 0;

        for (int[] edge : edges) {
            sum += edge[0] + edge[1];
        }

        // sum = n(n+1)/2 + (n-2) * center
        return (int) ((sum - n * (n + 1) / 2) / (n - 2));
    }
}