class Cashier {
    private final int n;
    private final double discountMultiplier;
    private final int[] itemPrices;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.itemPrices = new int[201];
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            itemPrices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double totalBill = 0.0;

        for (int i = 0; i < product.length; i++) {
            totalBill += (double) itemPrices[product[i]] * amount[i];
        }

        if (customerCount == n) {
            totalBill *= discountMultiplier;
            customerCount = 0;
        }

        return totalBill;
    }
}