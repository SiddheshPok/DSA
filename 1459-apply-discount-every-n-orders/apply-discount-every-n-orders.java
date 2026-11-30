class Cashier {
    int n;
    int discount;
    List<Integer> prod = new ArrayList<>();
    List<Integer> price = new ArrayList<>();
    int counter = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i = 0; i < products.length; i++) {
            prod.add(products[i]);
        }
        for(int j = 0; j < prices.length; j++) {
            price.add(prices[j]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for(int i = 0; i < amount.length; i++) {
            int index = prod.indexOf(product[i]);
            bill += amount[i] * price.get(index);
        }
        counter++;
        if(counter % n == 0) {
            bill = bill * ((100.0 - discount) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */