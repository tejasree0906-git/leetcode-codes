class Solution {
    public int secondHighest(String s) {
        return s.chars()
                .filter(Character::isDigit)
                .map(c -> c - '0')
                .distinct()
                .boxed()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1);
    }
}