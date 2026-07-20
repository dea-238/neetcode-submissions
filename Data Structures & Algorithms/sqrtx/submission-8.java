class Solution {
    public int mySqrt(int x) {
        int i=1;
        int j=x;
        int ans=0;
        while(i<=j){
            int mid=i+(j-i)/2;
            if((long)mid*mid==x){
                return mid;
            }
            else if((long)mid*mid<x){
                i=mid+1;
                ans=mid;
            }
            else{
                j=mid-1;
            }
        }
        return ans;
    }
}