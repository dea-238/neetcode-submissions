class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=Integer.MIN_VALUE;
        for(int n:piles){
            high=Math.max(high,n);
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            long total=0;
            for(int n:piles){
                total+=Math.ceil((double)n/mid);
            }
            if(total<=h){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}
