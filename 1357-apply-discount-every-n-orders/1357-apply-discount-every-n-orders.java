class Cashier {
    int number=0;
    int dist=0;
    int customerNumber = 1;
    Map<Integer,Integer> mp = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.number = n;
        this.dist=discount;
        for(int i=0;i<products.length;i++){
           mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        
        double sum = 0;
        if(customerNumber%number==0){
            double count = 0;
            for(int i=0;i<product.length;i++){
                count+=mp.get(product[i])*amount[i];
            }
            double t=(count*dist/100);
            sum+=count;
            sum-=t;
        }else{
            double count = 0;
            for(int i=0;i<product.length;i++){
                count+=mp.get(product[i])*amount[i];
            }
            sum+=count;
        }
        customerNumber+=1;
        // System.out.println(sum);
        return Double.valueOf(sum);
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */