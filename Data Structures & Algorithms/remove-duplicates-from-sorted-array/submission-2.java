class Solution {
    public int removeDuplicates(int[] nums) {
        int l=1;
        int r=1;
        while(r<=nums.length-1){
            if(nums[r]!=nums[r-1]){
                nums[l++]=nums[r];
            }
            r++;
        }
        return l;
    }
}