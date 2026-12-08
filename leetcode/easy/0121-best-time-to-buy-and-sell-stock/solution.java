class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0],profit=0;
        for(int i=0;i<prices.length;i++){
            buy = Math.min(prices[i],buy);
            if(profit<prices[i]-buy){
                profit=prices[i]-buy;
            }
        }
        return profit;
    }
}