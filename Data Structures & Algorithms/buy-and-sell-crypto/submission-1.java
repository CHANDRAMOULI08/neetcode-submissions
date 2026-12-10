class Solution {
    public int maxProfit(int[] prices) {
        int current_buy = prices[0];
        int maxProfit = 0;

        for(int i = 1; i< prices.length; i++){

            if(current_buy > prices[i]){
                current_buy = prices[i];
            }else if(current_buy < prices[i]){
                maxProfit = Math.max(maxProfit, prices[i]-  current_buy);
            }
        }

        return maxProfit;
        
    }
}
