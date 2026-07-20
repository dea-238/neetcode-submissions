class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        int buyPrice=prices[0];
        for(int sell:prices){
            buyPrice=Math.min(buyPrice,sell);
            maxprofit=Math.max(maxprofit, sell-buyPrice);
        }
        return maxprofit;
    }
}
