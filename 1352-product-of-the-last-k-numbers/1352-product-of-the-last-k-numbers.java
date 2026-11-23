class ProductOfNumbers {
    private List<Integer> prefix = new ArrayList<>();
    private int lastZero = -1; // stream index of the last zero
    private int count = 0;     // total numbers added

    public ProductOfNumbers() {
        prefix.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            lastZero = count;
            prefix.add(1); // restart the running product
        } else {
            prefix.add(prefix.get(prefix.size() - 1) * num);
        }
        count++;
    }

    public int getProduct(int k) {
        if (count - k <= lastZero) return 0; // window covers the last zero
        return prefix.get(count) / prefix.get(count - k);
    }
}