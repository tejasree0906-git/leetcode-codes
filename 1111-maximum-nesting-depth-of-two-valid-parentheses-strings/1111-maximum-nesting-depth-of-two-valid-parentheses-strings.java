class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        char[] chars = seq.toCharArray();
        int n = chars.length;
        int[] answer = new int[n];
        int depth = 0;

        for (int i = 0; i < n; i++) {
            if (chars[i] == '(') {
                answer[i] = (++depth) % 2;
            } else {
                answer[i] = (depth--) % 2;
            }
        }
        return answer;
    }
}