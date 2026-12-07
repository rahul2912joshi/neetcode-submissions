class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0],profit=0;
        for(int i=1; i<prices.length; i++){
            if(prices[i]<=buy) buy = prices[i];
            else{
                int profitNow = prices[i]-buy;
                if(profitNow > profit) profit=profitNow;
            }
        }
        return profit;
    }
}
