import java.util.stream.IntStream;

class Cashier {
    private final int n, discount;
    private final int[] price = new int[201];
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        IntStream.range(0, products.length).forEach(i -> price[products[i]] = prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long bill = IntStream.range(0, product.length)
                             .mapToLong(i -> (long) price[product[i]] * amount[i])
                             .sum();
        return count % n == 0 ? bill * (100.0 - discount) / 100.0 : (double) bill;
    }
}