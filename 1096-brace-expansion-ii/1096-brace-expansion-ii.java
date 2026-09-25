import java.util.*;

class Solution {
    private String s;
    private int i;

    private static class Node {
        String type;       // "letter", "union", "concat"
        String letter;
        List<Node> children = new ArrayList<>();
        Node(String type) { this.type = type; }
    }

    public List<String> braceExpansionII(String expression) {
        this.s = expression;
        this.i = 0;
        Node tree = parseExpr();
        Set<String> resultSet = evaluate(tree);
        List<String> result = new ArrayList<>(resultSet);
        Collections.sort(result);
        return result;
    }

    private Node parseExpr() {
        List<Node> terms = new ArrayList<>();
        terms.add(parseTerm());
        while (i < s.length() && s.charAt(i) == ',') {
            i++;
            terms.add(parseTerm());
        }
        if (terms.size() == 1) return terms.get(0);
        Node node = new Node("union");
        node.children = terms;
        return node;
    }

    private Node parseTerm() {
        List<Node> factors = new ArrayList<>();
        while (i < s.length() && s.charAt(i) != ',' && s.charAt(i) != '}') {
            factors.add(parseFactor());
        }
        if (factors.size() == 1) return factors.get(0);
        Node node = new Node("concat");
        node.children = factors;
        return node;
    }

    private Node parseFactor() {
        if (s.charAt(i) == '{') {
            i++;
            Node node = parseExpr();
            i++; // skip '}'
            return node;
        } else {
            int start = i;
            while (i < s.length() && Character.isLowerCase(s.charAt(i))) {
                i++;
            }
            Node node = new Node("letter");
            node.letter = s.substring(start, i);
            return node;
        }
    }

    private Set<String> evaluate(Node node) {
        switch (node.type) {
            case "letter": {
                Set<String> set = new HashSet<>();
                set.add(node.letter);
                return set;
            }
            case "union": {
                Set<String> result = new HashSet<>();
                for (Node child : node.children) {
                    result.addAll(evaluate(child));
                }
                return result;
            }
            case "concat": {
                Set<String> result = new HashSet<>();
                result.add("");
                for (Node child : node.children) {
                    Set<String> childSet = evaluate(child);
                    Set<String> next = new HashSet<>();
                    for (String a : result) {
                        for (String b : childSet) {
                            next.add(a + b);
                        }
                    }
                    result = next;
                }
                return result;
            }
            default:
                return new HashSet<>();
        }
    }
}