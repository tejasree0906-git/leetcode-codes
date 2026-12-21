import java.util.*;

class Solution {
    private char[] a, b;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray(); b = s2.toCharArray();
        n = a.length; m = b.length;
        final int O = 1000;
        boolean[][][] seen = new boolean[n + 1][m + 1][2000];
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{0, 0, 0});
        seen[0][0][O] = true;

        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            int i = cur[0], j = cur[1], d = cur[2];
            if (i == n && j == m && d == 0) return true;

            if (d == 0) {
                if (i < n && Character.isDigit(a[i])) {
                    int num = 0;
                    for (int k = i; k < n && k < i + 3 && Character.isDigit(a[k]); k++) {
                        num = num * 10 + (a[k] - '0');
                        push(stack, seen, k + 1, j, num, O);
                    }
                }
                if (j < m && Character.isDigit(b[j])) {
                    int num = 0;
                    for (int k = j; k < m && k < j + 3 && Character.isDigit(b[k]); k++) {
                        num = num * 10 + (b[k] - '0');
                        push(stack, seen, i, k + 1, -num, O);
                    }
                }
                if (i < n && j < m && Character.isLetter(a[i]) && a[i] == b[j])
                    push(stack, seen, i + 1, j + 1, 0, O);
            } else if (d > 0) {
                if (j < m) {
                    if (Character.isDigit(b[j])) {
                        int num = 0;
                        for (int k = j; k < m && k < j + 3 && Character.isDigit(b[k]); k++) {
                            num = num * 10 + (b[k] - '0');
                            push(stack, seen, i, k + 1, d - num, O);
                        }
                    } else push(stack, seen, i, j + 1, d - 1, O);
                }
            } else {
                if (i < n) {
                    if (Character.isDigit(a[i])) {
                        int num = 0;
                        for (int k = i; k < n && k < i + 3 && Character.isDigit(a[k]); k++) {
                            num = num * 10 + (a[k] - '0');
                            push(stack, seen, k + 1, j, d + num, O);
                        }
                    } else push(stack, seen, i + 1, j, d + 1, O);
                }
            }
        }
        return false;
    }

    private void push(Deque<int[]> st, boolean[][][] seen, int i, int j, int d, int O) {
        if (!seen[i][j][d + O]) {
            seen[i][j][d + O] = true;
            st.push(new int[]{i, j, d});
        }
    }
}