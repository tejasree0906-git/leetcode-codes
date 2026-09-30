class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int depth = 0;

        for (int i = 0; i < n; i++) {
            if (seq.charAt(i) == '(') {
                depth++;
                int group = depth % 2;
                answer[i] = group;
                stack.push(group);
            } else {
                int group = stack.pop();
                answer[i] = group;
                depth--;
            }
        }
        return answer;
    }
}