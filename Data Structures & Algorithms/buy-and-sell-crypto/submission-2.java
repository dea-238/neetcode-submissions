class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int maxprofit=0;
        for(int r=0; r<prices.length;r++){
            if(prices[l]<prices[r]){
                int profit=prices[r]-prices[l];
                maxprofit=Math.max(maxprofit,profit);
            }else{
                l=r;
            }
        }
        return maxprofit;
    }
}
