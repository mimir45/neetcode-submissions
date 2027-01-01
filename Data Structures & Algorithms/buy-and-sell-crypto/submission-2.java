class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int min = prices[0];

        for(int price : prices){
            if(price<min){
                min = price;
            }else{
                int diff = price-min;
                if(profit< diff){
                    profit = diff;
                }
            }
        }
        return profit;
        
    }
}
