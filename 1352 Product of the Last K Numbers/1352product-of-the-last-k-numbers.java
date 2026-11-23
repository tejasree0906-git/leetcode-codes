class ProductOfNumbers {
    private Deque<Integer> prefix = new ArrayDeque<>();
    private int sinceZero = 0; // numbers added since last zero

    public ProductOfNumbers() {
        prefix.addLast(1);
    }

    public void add(int num) {
        if (num == 0) {
            prefix.clear();
            prefix.addLast(1);
            sinceZero = 0;
        } else {
            prefix.addLast(prefix.peekLast() * num);
            sinceZero++;
        }
    }

    public int getProduct(int k) {
        if (k > sinceZero) return 0;
        Iterator<Integer> it = prefix.descendingIterator();
        int last = it.next();
        int target = 0;
        for (int i = 0; i < k; i++) target = it.next();
        return last / target;
    }
}