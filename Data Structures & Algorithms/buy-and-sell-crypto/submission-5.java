class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int minBuy=prices[0];
        for(int sell: prices){
            minBuy=Math.min(minBuy, sell);
            profit=Math.max(profit, sell-minBuy);
        }
        return profit;
    }
}
