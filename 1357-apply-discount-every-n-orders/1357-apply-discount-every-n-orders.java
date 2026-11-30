import java.util.*;

class Cashier {
    private final int n, discount;
    private final Map<Integer, Integer> price = new HashMap<>();
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) price.put(products[i], prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        long bill = 0;
        for (int i = 0; i < product.length; i++) bill += (long) price.get(product[i]) * amount[i];
        boolean discounted = (++count % n == 0);
        // pure integer math, one division at the end -> no floating-point drift
        return discounted ? (bill * (100L - discount)) / 100.0 : bill;
    }
}