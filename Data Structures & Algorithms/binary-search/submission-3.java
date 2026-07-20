class Solution {
    public int search(int[] nums, int target) {
        int l=0;
        int r=nums.length;
        while(l<r){
            int mid=(r-l)/2 +l;
            if(target==nums[mid]){
                return mid;
            }
            else if(target<=nums[mid]){
                r=mid;
            }
            else{
                l=mid+1;
            }
        }
        return -1;
    }
}
