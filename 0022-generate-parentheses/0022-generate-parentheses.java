class Solution {
    static class State {
        String str;
        int open, close;
        State(String str, int open, int close) {
            this.str = str;
            this.open = open;
            this.close = close;
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        Queue<State> queue = new LinkedList<>();
        queue.offer(new State("", 0, 0));

        while (!queue.isEmpty()) {
            State cur = queue.poll();
            if (cur.str.length() == 2 * n) {
                result.add(cur.str);
                continue;
            }
            if (cur.open < n) queue.offer(new State(cur.str + "(", cur.open + 1, cur.close));
            if (cur.close < cur.open) queue.offer(new State(cur.str + ")", cur.open, cur.close + 1));
        }
        return result;
    }
}