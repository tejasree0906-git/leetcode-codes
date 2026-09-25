import java.util.*;

class Solution {
    public List<String> braceExpansionII(String expression) {
        Deque<List<List<Set<String>>>> stack = new ArrayDeque<>();
        List<List<Set<String>>> level0 = new ArrayList<>();
        level0.add(new ArrayList<>());
        stack.push(level0);

        int n = expression.length();
        int i = 0;
        while (i < n) {
            char c = expression.charAt(i);
            if (c == '{') {
                List<List<Set<String>>> newLevel = new ArrayList<>();
                newLevel.add(new ArrayList<>());
                stack.push(newLevel);
            } else if (c == '}') {
                List<List<Set<String>>> top = stack.pop();
                Set<String> unioned = evalLevel(top);
                List<List<Set<String>>> parent = stack.peek();
                List<Set<String>> currentTerm = parent.get(parent.size() - 1);
                currentTerm.add(unioned);
            } else if (c == ',') {
                stack.peek().add(new ArrayList<>());
            } else {
                int j = i;
                while (j < n && Character.isLowerCase(expression.charAt(j))) {
                    j++;
                }
                Set<String> letter = new HashSet<>();
                letter.add(expression.substring(i, j));
                List<List<Set<String>>> level = stack.peek();
                level.get(level.size() - 1).add(letter);
                i = j - 1;
            }
            i++;
        }

        List<List<Set<String>>> top = stack.pop();
        Set<String> result = evalLevel(top); // TreeSet -> already sorted
        return new ArrayList<>(result);
    }

    private Set<String> evalLevel(List<List<Set<String>>> level) {
        Set<String> result = new TreeSet<>();
        for (List<Set<String>> term : level) {
            Set<String> merged = new HashSet<>();
            merged.add("");
            for (Set<String> factor : term) {
                Set<String> next = new HashSet<>();
                for (String a : merged) {
                    for (String b : factor) {
                        next.add(a + b);
                    }
                }
                merged = next;
            }
            result.addAll(merged);
        }
        return result;
    }
}