class Solution {
    public int removeDuplicates(int[] nums) {
        int l=0;
        int r=1;
        while(r<=nums.length-1){
            if(nums[l]!=nums[r]){
                nums[++l]=nums[r];
            }
            r++;
        }
        return l+1;
    }
}