class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        return bulbs.stream()
            .collect(Collectors.groupingBy(b -> b, TreeMap::new, Collectors.counting()))
            .entrySet().stream()
            .filter(e -> e.getValue() % 2 == 1)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}