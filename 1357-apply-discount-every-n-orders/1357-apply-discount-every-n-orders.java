class Cashier {
    int n, count;
    double discount;
    Map<Integer, Integer> items ;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = (double)discount;
        this.items = new HashMap<>();
        int len = products.length;
        for(int i=0; i<len; i++){
            this.items.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        this.count += 1;
        double totalBill = 0;
        int len = product.length;
        for(int i=0; i<len; i++){
            totalBill += (double)this.items.get(product[i])*amount[i];
        }
        if(count%n == 0) totalBill = totalBill*(double)((100.0 - discount)/100.0);
        return totalBill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */