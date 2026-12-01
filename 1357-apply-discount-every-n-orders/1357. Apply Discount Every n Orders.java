class Cashier {

    int n;
    int discount;
    Map<Integer, Integer> price = new HashMap<>();
    int current = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for(int i=0; i<products.length; i++)
        {
            price.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {

        current++;
        double billAmount = 0;

        for(int i=0; i<product.length; i++)
        {
            // IO.println(i + " " + prices.length + " " + product[i]);
            billAmount += (amount[i] * price.get(product[i])*1.0);
        }

        if(current % n == 0)
        {
            billAmount = billAmount * ((100 - this.discount)/100.0);
        }

        return billAmount;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */