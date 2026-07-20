class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=Arrays.stream(weights).max().getAsInt();
        int high=0;
        for(int n:weights){
            high+=n;
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canShip(weights,days,mid)){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public boolean canShip(int[] weights, int d, int cap){
        int curr=0;
        int days=1;
        for(int n: weights){
            if(curr+n>cap){
                days++;
                curr=0;
            }
            curr+=n;
            if(days>d) return false;
        }
        return true;
    }
}