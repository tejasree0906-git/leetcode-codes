class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int[] answer = new int[seq.length()];
        int depth = 0;
        for (int i = 0; i < seq.length(); i++) {
            depth += seq.charAt(i) == '(' ? 1 : 0;
            answer[i] = depth % 2;
            depth -= seq.charAt(i) == ')' ? 1 : 0;
        }
        return answer;
    }
}